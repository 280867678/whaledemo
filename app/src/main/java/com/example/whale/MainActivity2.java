package com.example.whale;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;


import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.whale.activity.DYGANGActivity;
import com.example.whale.activity.HomeActivity;
import com.example.whale.activity.Kan360Activity;
import com.example.whale.data.sql.WebSourceIndexData;
import com.example.whale.fragment.CategoryFragment;
import com.example.whale.thread.ThreadPoolProxyFactory;
import com.example.whale.util.SPUtils;
//import com.gargoylesoftware.htmlunit.BrowserVersion;
//import com.gargoylesoftware.htmlunit.WebClient;
//import com.gargoylesoftware.htmlunit.html.HtmlPage;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

//import org.apache.commons.logging.LogFactory;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.litepal.LitePal;
import org.seimicrawler.xpath.JXDocument;
import org.seimicrawler.xpath.JXNode;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.logging.Level;

//import cn.wanghaomiao.xpath.model.JXDocument;
import me.tvspark.model.analyzeRule.AnalyzeRule;

public class MainActivity2 extends AppCompatActivity implements SearchView.OnQueryTextListener{
    private ListView listView;
    private ArrayAdapter<String> adapter;
    private SearchView searchView;
//    private String[] fruits = {
//    };
    private ArrayList<String> fruits = new ArrayList<>();


    String html="<a href=\"/index.php/vod/detail/id/100320.html\" title=\"茜茜公主第二季\" class=\"module-poster-item module-item\">\n" +
            "     <div class=\"module-item-cover\">\n" +
            "      <div class=\"module-item-note\">\n" +
            "       更新至第03集\n" +
            "      </div>\n" +
            "      <div class=\"module-item-douban\">\n" +
            "       豆瓣:0.0分\n" +
            "      </div>\n" +
            "      <div class=\"module-item-pic\"><img class=\"lazy lazyload\" data-original=\"https://img.liangzipic.com/upload/vod/20230311-1/62b2b87f4c3d66c482e0e4ddea9a1ba4.jpg\" alt=\"茜茜公主第二季\" referrerpolicy=\"no-referrer\" src=\"/mxtheme/images/load.gif\">\n" +
            "      </div> <i class=\"icon-play\"></i>\n" +
            "     </div>\n" +
            "     <div class=\"module-poster-item-info\">\n" +
            "      <div class=\"module-poster-item-title\">\n" +
            "       茜茜公主第二季\n" +
            "      </div>\n" +
            "     </div> </a>";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);
        Element htmlElement= Jsoup.parse(html);
        htmlElement = htmlElement.selectFirst("a");
        Log.e("XXXtitle:",htmlElement.attr("title").trim().toString());
        Log.e("XXXhref:",htmlElement.attr("href"));


        Log.e("XXXHEL:",htmlElement.toString());


        Log.e("XXXtitle1:",htmlElement.text());
        Log.e("XXXhref1:",htmlElement.text());
        listView = (ListView) findViewById(R.id.listview);
        searchView = (SearchView) findViewById(R.id.searchview);

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, fruits);
        listView.setAdapter(adapter);

        searchView.setOnQueryTextListener(this);


        Button button = findViewById(R.id.button);
        EditText et = findViewById(R.id.et1);
        EditText et2 = findViewById(R.id.et2);
        EditText et3 = findViewById(R.id.et3);
        TextView textView2 = findViewById(R.id.textView2);
        TextView textView3 = findViewById(R.id.textView3);
        Button button6 = findViewById(R.id.button6);
        button6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity2.this, HomeActivity.class));
            }
        });
        Button button7 = findViewById(R.id.button7);
        button7.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity2.this, DYGANGActivity.class));
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity2.this, MainActivity.class));
            }
        });

        Button button2 = findViewById(R.id.button2);
        button2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDialo();
            }
        });
        Button button3 = findViewById(R.id.button3);
        button3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                OkGo.<String>get(APP.WEB_SOURCE_URL)
                        .headers("User-Agent", "Mozilla/5.0 (Linux; Android 12; 22081212C Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/95.0.4638.74 Mobile Safari/537.36")
                        .execute(new StringCallback() {
                            @Override
                            public void onSuccess(Response<String> response) {
                                html = response.body();
                            }
                        });
            }
        });
        AnalyzeRule analyzeRule = new AnalyzeRule();
        Button button4 = findViewById(R.id.button4);
        button4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (html != null && !html.equals("")) {
                    List<Object> elements = analyzeRule.setContent(html).getElements(et.getText().toString());
                    setTitle(String.valueOf(elements.size()));
                    if (elements.size() > 0) {
                        textView2.setText(elements.get(0).toString());
                    }
                }
            }
        });

        Button button5 = findViewById(R.id.button5);
        button5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (html != null && !html.equals("")) {
                    String str = analyzeRule.setContent(et3.getText().toString()).getString(et2.getText().toString());
                    textView3.setText(str);
                }
            }
        });
        Button button8 = findViewById(R.id.button8);
        button8.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
//               initTab();
                startActivity(new Intent(MainActivity2.this, Kan360Activity.class));

            }
        });

        Button htmlunit = findViewById(R.id.htmlunit);
        htmlunit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {


            }
        });

    }

    int checkedItem = 0; //默认选中的item

    private void showDialo() {
        AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity2.this);
        builder.setTitle("你选择网站是：");
        List<WebSourceIndexData> listw = LitePal.findAll(WebSourceIndexData.class);
        String[] cities = {"北京", "上海", "广州", "深圳", "杭州", "天津", "成都"};
//        Log.e("BBGGGGGGGGGGGGGGG;cities;size:", String.valueOf(cities.length));
//        Log.e("BBGGGGGGGGGGGGGGG;cities;2size:", String.valueOf(listw.size()));
        if (listw.size() > 0) {
            cities = new String[listw.size()];
            for (int i = 0; i < listw.size(); i++) {
                if (listw.get(i).getWebSourceBaseUrl().equals(APP.WEB_SOURCE_URL)) {
                    checkedItem = i;
                }
//                        cities = null;
                Log.e("网站名字：" + i, listw.get(i).getWebSourceSiteName());
                cities[i] = listw.get(i).getWebSourceSiteName();
            }
        }
        builder.setSingleChoiceItems(cities, checkedItem, new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                checkedItem = which;
            }
        });
        //设置正面按钮
        String[] finalCities = cities;
        builder.setPositiveButton("确认", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();

                SPUtils.editor.putString("cur_url_index", listw.get(checkedItem).getWebSourceBaseUrl()).apply();
                APP.WEB_SOURCE_URL = listw.get(checkedItem).getWebSourceBaseUrl();
//                startActivity(new Intent(MainActivity2.this,MainActivity.class));
            }
        });
        //设置反面按钮
        builder.setNegativeButton("取消", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }



    //            单击搜索按钮时激发该方法
    @Override
    public boolean onQueryTextSubmit(String query) {
        fruits.add(query);
        String ua="Mozilla/5.0 (Linux; Android 12; Redmi K30 Pro Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/99.0.4844.88 Mobile Safari/537.36";

//        Toast.makeText(MainActivity2.this,"您选择的是："+query,
//                Toast.LENGTH_SHORT).show();
        OkGo.<String>get("http://www.huamaotv.com/index.php?m=vod-search&wd="+query)
                .headers("User-Agent",ua)
                .execute(new StringCallback() {
                    @Override
                    public void onSuccess(Response<String> response) {
Log.e("html:",response.body());

//                        {
//                            "名称": "花猫TV",
//                                "搜索链接": "",
//                                "搜索UA": "User-Agent#Mozilla/5.0 (Linux; Android 12; Redmi K30 Pro Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/99.0.4844.88 Mobile Safari/537.36",
//                                "播放UA": "",
//                                "网页搜索链接": "http://www.huamaotv.com/index.php?m=vod-search&wd={wd}",
//                                "网页搜索API": "",
//                                "搜索影片名": "//h4[@class=&&&stui-vodlist__title&&&]/a/@title",
//                                "搜索影片ID": "//li[@class=&&&stui-vodlist__item&&&]/a/@href",
//                                "搜索影片图片": "//a[@class=&&&stui-vodlist__thumb lazyload&&&]/@data-original",
//                                "搜索影片状态": "//span[@class=&&&pic-text&&&]/text()",
//                                "详情页地址": "http://www.huamaotv.com/detail/{id}.html",
//                                "详情影片名": "//h3[@class=&&&title&&&]/text()",
//                                "详情剧情": "//span[@class=&&&left text-muted&&&]/text()",
//                                "详情图片": "//img[@class=&&&img-responsive lazyload&&&]/@data-original",
//                                "详情播放列表": "//ul[@class=&&&stui-content__playlist clearfix&&&]",
//                                "详情线路名": "//div[@class=&&&stui-pannel__head clearfix&&&]/h3/text()",
//                                "详情集数名": "//li/a/text()",
//                                "详情集数链接": "//li/a/@href"
//                        },
                        JXDocument jxDocuments =JXDocument.create(response.body());;
                        List<Object> rs1 = jxDocuments.sel("//h4[@class=‘stui-vodlist__title’]/a/@title");
                        Log.e("影片名称:", String.valueOf(rs1.size()));
                        for (Object o:rs1){
                            if (o instanceof Element){
                                int index = ((Element) o).siblingIndex();
                                System.out.println(index+((Element) o).text());
                            }
                            Log.e("影片名称:",o.toString());
//                            System.out.println(o.toString());
                        }
//                        JXNode node = jxDocuments.selNOne("//a[@class=‘stui-vodlist__thumb lazyload’]/@data-original");
//                        Log.e("影片名称：" , node.asString());

//                        JXDocument jxDocument = JXDocument.create(response.body());
//                        List<Object> rs = jxDocument.sel("//a[@class='stui-vodlist__thumb lazyload']//@data-original");
//                        for (Object o:rs){
////                            if (o instanceof Element){
////                                int index = ((Element) o).siblingIndex();
////                                System.out.println(index);
////                            }
//                            Log.e("搜索影片图片:",o.toString());
////                            System.out.println(o.toString());
//                        }


                        //		{
//	        "名称": "农民影视",
//	        "搜索链接": "",
//	        "搜索UA": "User-Agent#Mozilla/5.0 (Linux; Android 12; Redmi K30 Pro Build/SKQ1.220303.001; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/99.0.4844.88 Mobile Safari/537.36",
//	        "播放UA": "",
//	        "网页搜索链接": "https://v.xiangdao.me/index.php?m=vod-search&wd={wd}",
//	        "网页搜索API": "",
//	        "搜索影片名": "//div[@class=&&&txt  txtHeight&&&]/span[@class=&&&sTit&&&]/text ()",
//	        "搜索影片ID": "//div[@class=&&&pic&&&]/a/@href",
//	        "搜索影片图片": "//div[@class=&&&pic&&&]/a/img/@data-src",
//	        "搜索影片状态": "//span[@class=&&&sStyle&&&]/text()",
//	        "详情页地址": "https://v.xiangdao.me/vod-detail-id-{id}.html",
//	        "详情影片名": "//section[@class=&&&page-bd&&&]/h1/a/text()",
//	        "详情剧情": "//article[@class=&&&detail-con&&&]/p/text()",
//	        "详情图片": "//section[@class=&&&page-hd&&&]/a/img/@src",
//	        "详情播放列表": "//div[@class=&&&bd&&&]/div",
//	        "详情线路名": "//div[@class=&&&hd&&&]/ul/li/a/text()",
//	        "详情集数名": "//ul/li/a/text()",
//	        "详情集数链接": "//ul/li/a/@href"
//	    }


//                        "搜索影片名": "//h4[@class=&&&stui-vodlist__title&&&]/a/@title",
//                                "搜索影片ID": "//li[@class=&&&stui-vodlist__item&&&]/a/@href",
//                                "搜索影片图片": "//a[@class=&&&stui-vodlist__thumb lazyload&&&]/@data-original",
//                                "搜索影片状态": "//span[@class=&&&pic-text&&&]/text()",
//                                "详情页地址": "http://www.huamaotv.com/detail/{id}.html",
//                                "详情影片名": "//h3[@class=&&&title&&&]/text()",
//                                "详情剧情": "//span[@class=&&&left text-muted&&&]/text()",
//                                "详情图片": "//img[@class=&&&img-responsive lazyload&&&]/@data-original",
//                                "详情播放列表": "//ul[@class=&&&stui-content__playlist clearfix&&&]",
//                                "详情线路名": "//div[@class=&&&stui-pannel__head clearfix&&&]/h3/text()",
//                                "详情集数名": "//li/a/text()",
//                                "详情集数链接": "//li/a/@href"
                        String xpath="//h4[@class=stui-vodlist__title]/a/@title";
                        String doc = response.body();
//                        JXDocument jxDocument = new JXDocument(doc);
//                        List<Object> rs = jxDocument.sel(xpath);
//                        for (Object o:rs){
//                            if (o instanceof Element){
//                                int index = ((Element) o).siblingIndex();
//                                System.out.println(index);
//                            }
//                            Log.e("OOOOOOOOOOOO:",o.toString());
//                            System.out.println(o.toString());
//                        }
                    }
                });



        return false;
    }
    //            用户输入时激发该方法
    @Override
    public boolean onQueryTextChange(String newText) {
        adapter.getFilter().filter(newText);
        return true;
    }



    //电脑UA,模拟谷歌浏览器
    String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36";




    private void initTab() {
        ThreadPoolProxyFactory.getNormalThreadPoolProxy().execute(new Runnable() {
            @Override
            public void run() {
                try {

                    HashMap<String, String> headers = new HashMap<String, String>();
                    headers.put("User-Agent", userAgent);//tmap.put("token","tonken值");

//获取请求连接
                    Connection con = Jsoup.connect("https://www.360kan.com").headers(headers);
                    //解析请求结果
                    Document doc = con.get();
                    Log.e("doc:",doc.toString());
//                    List<CategoryFragment> fgLists = new ArrayList<>();
//
//                    // 找到所有链接
//                    Elements elements = doc.select("[align=middle]");//<td align="middle" width="265" class="more"><a href="/ys/">更多...</a></td>
//                    int i = 0;
//                    for (Element element : elements) {
//                        System.out.println(element.selectFirst("a").attr("href") + " u " + element.text());
//                        if (i == elements.size() - 1) {
//                            continue;
//                        }
//                        runOnUiThread(new Runnable() {
//                            @Override
//                            public void run() {
//                                fgLists.add(CategoryFragment.newInstance(element.text(), BaseUrl + element.selectFirst("a").attr("href")));
//
//                            }
//                        });
//                        i++;
//                    }
//
//
//                    runOnUiThread(new Runnable() {
//                        @Override
//                        public void run() {
////                            viewPager.setAdapter(new ViewPagerAdapter(getSupportFragmentManager(), fgList));
////                            tabLayout.setupWithViewPager(viewPager);
//                            adapter.add(fgLists);
//                            dialog1.dismiss();
//                        }
//                    });

                } catch (Exception e) {
                    Log.e("", "runDYGANGActivity: 加载网页错误:" + e.getMessage());
//                    handler.sendEmptyMessage(10);
                }
            }
        });

    }












}