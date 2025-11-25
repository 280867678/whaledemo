package com.example.whale.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.bumptech.glide.Glide;
import com.example.whale.R;
import com.example.whale.activity.DYGANGActivity;
import com.example.whale.activity.DetailActivity2;
import com.example.whale.activity.KSYPlayerActivity;
import com.example.whale.data.bean.ListItem;
import com.example.whale.thread.ThreadPoolProxyFactory;
import com.lzy.okgo.OkGo;
import com.lzy.okgo.callback.StringCallback;
import com.lzy.okgo.model.Response;

import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class CategoryFragment extends BaseFragment {
    private static String BaseUrl="http://www.dygangs.net";
    String title, content;
    RecyclerView rv;
    ListView listView;
    SwipeRefreshLayout srfl;
    //电脑UA,模拟谷歌浏览器
    String userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/97.0.4692.99 Safari/537.36";
    CustomListAdapter adapter;
    SearchView searchview;
//    Handler handler = new Handler(new Handler.Callback() {
//        @Override
//        public boolean handleMessage(@NonNull Message msg) {
//            int i = msg.what;
//            if (i == 0) {
//                ArrayList<ListItem> lists = (ArrayList<ListItem>) msg.obj;
//
//                adapter.add(lists);
//                srfl.setRefreshing(false);
//
//            }
//
//
//            return false;
//        }
//    });
    int page=1;
    private ArrayList<ListItem> list = new ArrayList<>();

    public CategoryFragment() {

    }


    public static CategoryFragment newInstance(String title, String content) {
        CategoryFragment fragment = new CategoryFragment();
        fragment.title = title;
        fragment.content = content;
        return fragment;
    }

//    @Override
//    public void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//
//    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
//        View view = inflater.inflate(R.layout.fragment_category, container, false);
//        rv = view.findViewById(R.id.rv);
        if (mRootView == null) {
            mRootView = inflater.inflate(getLayoutId(), container, false);
            initView();
        }
        if(!isPrepareView){
            isPrepareView = true;
        }
        return mRootView;

    }


//    @Override
//    public void onResume() {
//        super.onResume();
//        Toast.makeText(getContext(), content, Toast.LENGTH_SHORT).show();
//        initData(content);
//    }

    /**
     * 由子类实现
     *
     * @return 返回子类的布局id
     */
    @Override
    public int getLayoutId() {
        return R.layout.fragment_category;
    }

    /**
     * 加载数据的方法，由子类实现
     */
    @Override
    public void initData() {
        initData(content+"index.htm");
    }
private boolean isLoadMore=false;

    @Override
    protected void initView() {
        listView = mRootView.findViewById(R.id.listview);
        srfl = mRootView.findViewById(R.id.srfl);
        srfl.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                isLoadMore=false;
                initData(content+"index.htm");

            }
        });
        adapter = new CustomListAdapter(mRootView.getContext(), new ArrayList());
        listView.setAdapter(adapter);
        listView.setOnScrollListener(new AbsListView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(AbsListView view, int scrollState) {
                switch (scrollState){
                    //当不滚动的时候
                    case AbsListView.OnScrollListener.SCROLL_STATE_IDLE:

                        //判断是否是最底部
                        if(view.getLastVisiblePosition()==(view.getCount())-1){
                            srfl.setRefreshing(true);
                            page++;
                            Toast.makeText(mRootView.getContext(), "加载更多！！！", Toast.LENGTH_SHORT).show();
                            isLoadMore=true;
                            initData(content+"index_"+page+".htm");

//                            adapter.notifyDataSetChanged();
                        }
                        break;
                }
            }

            @Override
            public void onScroll(AbsListView view, int firstVisibleItem, int visibleItemCount, int totalItemCount) {

            }
        });

        searchview = mRootView.findViewById(R.id.searchview);
        searchview.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {

                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                return false;
            }
        });
    }

    private void initData(String link) {
        ThreadPoolProxyFactory.getNormalThreadPoolProxy().execute(new Runnable() {
            @Override
            public void run() {
                try {
//        OkGo.<String>get(url).headers("User-Agent", userAgent)
//                .execute(new StringCallback() {
//                    @Override
//                    public void onSuccess(Response<String> response) {
                    HashMap<String, String> headers = new HashMap<String, String>();
                    headers.put("User-Agent",userAgent);//tmap.put("token","tonken值");
Log.e("Link:",link);
//获取请求连接
                    Connection con = Jsoup.connect(link).headers(headers);
                    //解析请求结果
                    Document doc = con.get();
//                        Element element1 = Jsoup.parse(response.body());
//                        Log.e("doc:",doc.outerHtml());
                        Elements elements = doc.select("[width=388]");
                        ;
//				System.out.println(element);
//				Elements elements=element.getElementsByClass("widget box row");
                     ArrayList<ListItem> listssss = new ArrayList<>();
                        for (Element e : elements) {
                            ListItem item = new ListItem();
                            Element afirst = e.selectFirst("a");

                            String link = afirst.attr("href");
                            Element imgfirst = e.select("img").first();
                            String img = imgfirst.attr("src");
//                            Log.e("img:",img);
//                            Log.e("link:",BaseUrl+link);
                            String title = imgfirst.attr("alt");

                            Elements tdList = e.select("td");
                            String time = tdList.get(2).text();

                            String info = e.selectFirst("[valign=top]").text();
                            StringBuffer sb = new StringBuffer();
                            String[] split = info.split("◎");
                            for (String str:split) {
                                if(str.equals(" 简介：")){
                                    sb.append(str).append("\n");
                                }else {
                                    sb.append("◎").append(str).append("\n");
                                }
                            }
                            info=sb.toString();
//                            System.out.println(info + "：" + i);
                            item.setImg(img);
                            item.setInfo(info);
                            item.setTime(time);
                            item.setLink(BaseUrl+link);
                            item.setTitle(title);
                            listssss.add(item);
                        }


//                    if (list.size() != 0) {
//                        Message obtain = Message.obtain();
//                        obtain.what = 0;
//                        obtain.obj = list;
//                        handler.sendMessage(obtain);
//                    }

                    getActivity().runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            if(isLoadMore){
                                adapter.addData(listssss);
                            }else {
                                adapter.setData(listssss);
                            }

                            srfl.setRefreshing(false);
                        }
                    });




//                    }
//                });


                } catch (Exception e) {
                    Log.e("CategoryFragment", "run: 加载网页错误:" + e.getMessage());
//                    handler.sendEmptyMessage(10);
                }
            }
        });
    }

    public String getTitle() {
        return title;
    }

    public class CustomListAdapter extends BaseAdapter {

        private ArrayList<ListItem> listData;
        private LayoutInflater layoutInflater;

        public CustomListAdapter(Context context, ArrayList listData) {
            this.listData = listData;
            layoutInflater = LayoutInflater.from(context);
        }

        @Override
        public int getCount() {
            return listData.size();
        }

        @Override
        public Object getItem(int position) {
            return listData.get(position);
        }

        @Override
        public long getItemId(int position) {
            return position;
        }

        public View getView(int position, View convertView, ViewGroup parent) {
            ListItem newsItem = (ListItem) listData.get(position);
            ViewHolder holder;
            if (convertView == null) {
                convertView = layoutInflater.inflate(R.layout.list_item_layout, null);
                holder = new ViewHolder();
                holder.titleView = (TextView) convertView.findViewById(R.id.titleTextView);
                holder.descriptionView = (TextView) convertView.findViewById(R.id.descriptionTextView);
                holder.imageView = (ImageView) convertView.findViewById(R.id.imageView);
                holder.tvLabel = (TextView) convertView.findViewById(R.id.tv_label);
                holder.imageitem  = convertView.findViewById(R.id.imageitem);

                convertView.setTag(holder);
            } else {
                holder = (ViewHolder) convertView.getTag();
            }
            holder.imageitem.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(holder.imageitem.getContext(), newsItem.getLink(), Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(v.getContext(), DetailActivity2.class);
                    intent.putExtra("link", newsItem.getLink());
                    intent.putExtra("title", newsItem.getTitle());
                    intent.putExtra("info", newsItem.getInfo());
                    intent.putExtra("time", newsItem.getTime());
                    intent.putExtra("img", newsItem.getImg());
                    startActivity(intent);
                }
            });

            holder.titleView.setText(newsItem.getTitle());
            holder.descriptionView.setText(newsItem.getInfo());
            holder.tvLabel.setText(newsItem.getTime());
//            holder.imageView.setImageResource(newsItem.getImageUrl());
            Glide.with(holder.imageView.getContext()).load(newsItem.getImg()).into(holder.imageView);
            return convertView;
        }

        public void addData(ArrayList<ListItem> list) {
            if(list != null){
                listData.addAll(list);
                notifyDataSetChanged();
            }

        }

        public void setData(ArrayList<ListItem> list) {
            if(list != null){
                listData.clear();
                listData.addAll(list);
                notifyDataSetChanged();
            }

        }

        class ViewHolder {
            TextView titleView;
            TextView descriptionView;
            ImageView imageView;
            TextView tvLabel;
            LinearLayout imageitem;
        }

    }

}