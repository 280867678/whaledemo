package com.example.whale.activity;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.app.Dialog;
import android.os.Bundle;
import android.util.Log;

import com.example.whale.R;

import com.example.whale.fragment.CategoryFragment;
import com.example.whale.thread.ThreadPoolProxyFactory;
import com.example.whale.util.HttpUtil;
import com.google.android.material.tabs.TabLayout;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class DYGANGActivity extends AppCompatActivity {
    private String BaseUrl = "http://www.dygangs.net";
    //电脑UA,模拟谷歌浏览器
    String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36";
    AlertDialog.Builder dialog;
    Dialog dialog1;
//    List<CategoryFragment> fgList = new ArrayList<>();
    ViewPager viewPager;
    TabLayout tabLayout;
    ViewPagerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dygangactivity);
        dialog = new AlertDialog.Builder(DYGANGActivity.this);
        dialog.setTitle("数据加载中，请稍后！！！");
        dialog.setCancelable(false);
        dialog.setView(R.layout.cust_dialog);
        dialog1 = dialog.show();
//        dialog1.dismiss();
        viewPager = (ViewPager) findViewById(R.id.viewPager);


        tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        adapter = new ViewPagerAdapter(getSupportFragmentManager(), new ArrayList<>());
        viewPager.setAdapter(adapter);
        tabLayout.setupWithViewPager(viewPager);

//new Thread(new Runnable() {
//    @Override
//    public void run() {
//        Log.e("f", HttpUtil.doGet(BaseUrl));
//    }http://www.dygangs.net/
//}).start();
        initTab();
    }

    private void initTab() {
        ThreadPoolProxyFactory.getNormalThreadPoolProxy().execute(new Runnable() {
            @Override
            public void run() {
                try {

                    HashMap<String, String> headers = new HashMap<String, String>();
                    headers.put("User-Agent", userAgent);//tmap.put("token","tonken值");

//获取请求连接
                    Connection con = Jsoup.connect(BaseUrl).headers(headers);
                    //解析请求结果
                    Document doc = con.get();
                    List<CategoryFragment> fgLists = new ArrayList<>();

                    // 找到所有链接
                    Elements elements = doc.select("[align=middle]");//<td align="middle" width="265" class="more"><a href="/ys/">更多...</a></td>
                    int i = 0;
                    for (Element element : elements) {
                        System.out.println(element.selectFirst("a").attr("href") + " u " + element.text());
                        if (i == elements.size() - 1) {
                            continue;
                        }
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                fgLists.add(CategoryFragment.newInstance(element.text(), BaseUrl + element.selectFirst("a").attr("href")));

                            }
                        });
                              i++;
                    }


                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
//                            viewPager.setAdapter(new ViewPagerAdapter(getSupportFragmentManager(), fgList));
//                            tabLayout.setupWithViewPager(viewPager);
                            adapter.set(fgLists);
                            dialog1.dismiss();
                        }
                    });

                } catch (Exception e) {
                    Log.e("", "runDYGANGActivity: 加载网页错误:" + e.getMessage());
//                    handler.sendEmptyMessage(10);
                }
            }
        });

    }

    /**
     * ViewPager的适配器。
     */
    class ViewPagerAdapter extends FragmentPagerAdapter {

        List<CategoryFragment> fragmentList;

        public ViewPagerAdapter(FragmentManager fm, List<CategoryFragment> fragmentList) {
            super(fm);
            this.fragmentList = fragmentList;
        }

        @Override
        public Fragment getItem(int position) {
            return fragmentList.get(position);
        }

        @Override
        public int getCount() {
            return fragmentList.size();
        }

        @Override
        public CharSequence getPageTitle(int position) {
            return fragmentList.get(position).getTitle();
        }

        public void add(List<CategoryFragment> fgList) {
            fragmentList.addAll(fgList);
            notifyDataSetChanged();
        }
        public void set(List<CategoryFragment> fgList) {
            fragmentList.clear();
            fragmentList.addAll(fgList);
            notifyDataSetChanged();
        }

    }

    private void initData() {
        try {
            // TODO 自动生成的方法存根
            // 获取页面内容
            Document doc = Jsoup.connect("http://www.dygangs.net/").get();

            // 找到所有链接
            Element element = doc.select("[align=right]").first();//<td align="right" width="265" class="more"><a href="/ys/">更多...</a></td>


            Element links1 = doc.getElementById("tab1_div_1"); // tab1_div_1
            System.out.println("link:" + element.toString());
            Elements border1 = links1.getElementsByClass("border1");
            Elements links = new Elements();
//		     for (Element element : border1) {
//		    	 links.add(element.select("a").first());
//			}

            // 遍历链接
            for (Element link : border1) {
                // 提取链接文本和URL
                String linkText = link.text();
                String linkUrl = link.attr("href");
//		        System.out.println("link:"+link.toString());
                Element href = link.select("a").first();
                linkUrl = href.attr("href");
                Element pic = link.select("img").first();
                String img = pic.attr("src");
                linkText = pic.attr("alt");
//		        if( pic != null){
//		        	img= pic.attr("src");
//		        }else {
//					img="null";
//				}

//		        System.out.println("linkText:"+linkText + " linkUrl:" + linkUrl+"   img:"+img);

//		        Elements h = link.select("a[href]");
//		        System.out.println("h:"+h.toString());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}