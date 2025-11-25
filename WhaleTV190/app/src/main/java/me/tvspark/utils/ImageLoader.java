package me.tvspark.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bumptech.glide.DrawableTypeRequest;
import com.bumptech.glide.GenericRequestBuilder;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.load.model.LazyHeaders;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.SimpleTarget;
import com.bumptech.glide.signature.ApplicationVersionSignature;
import com.tencent.sonic.sdk.SonicSessionConnection;
import jp.wasabeef.blurry.Blurry;
import jp.wasabeef.blurry.internal.Blur;
import jp.wasabeef.blurry.internal.BlurTask;
import me.tvspark.CApplication;
import me.tvspark.common.view.BaseActivity;
import me.tvspark.model.WebSourceManager;
import me.tvspark.R;

/* loaded from: classes.dex */
public class ImageLoader {

    /* loaded from: classes.dex */
    public interface ImgLoadCallback {
        void onReady();
    }

    private static GlideUrl Wwwwwwwwwwwwwwwwwwwwww(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            str2 = WebSourceManager.dg() != null ? WebSourceManager.dg().getWebSourceBaseUrl() : "none";
        }
        LazyHeaders.Builder Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww = new LazyHeaders.Builder().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(SonicSessionConnection.HTTP_HEAD_FILED_USER_AGENT, CApplication.userAgent);
        if (!TextUtils.isEmpty(str2) && !str2.equals("none")) {
            Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww("Referer", str2);
        }
        return new GlideUrl(str, Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww.Ooooooo());
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, ImageView imageView, String str2) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        if ((context instanceof BaseActivity) && ((BaseActivity) context).isFinishing()) {
            return;
        }
        Glide.Wwwwwwwwwwwwwwwwwwwwwwwwww(context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((RequestManager) Wwwwwwwwwwwwwwwwwwwwww(str, str2)).IIll().IIllllllll().IIlllllll().IIllllll().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, ImageView imageView) {
        if (imageView == null) {
            return;
        }
        if ((context instanceof BaseActivity) && ((BaseActivity) context).isFinishing()) {
            return;
        }
        RequestManager Wwwwwwwwwwwwwwwwwwwwwwwwww = Glide.Wwwwwwwwwwwwwwwwwwwwwwwwww(context);
        ((DrawableTypeRequest) ((DrawableTypeRequest) Wwwwwwwwwwwwwwwwwwwwwwwwww.Wwwwwwwwwwwwwwwwwwwwwwwwww(Integer.class).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(ApplicationVersionSignature.Wwwwwwwwwwwwwwwwwwwww(Wwwwwwwwwwwwwwwwwwwwwwwwww.context))).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Integer.valueOf((int) R.drawable.bg_place_holder_horizontal_small))).IIll().IIllllllll().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Context context, String str, String str2, ImageView imageView, final ImgLoadCallback imgLoadCallback) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        if ((context instanceof BaseActivity) && ((BaseActivity) context).isFinishing()) {
            return;
        }
        Glide.Wwwwwwwwwwwwwwwwwwwwwwwwww(context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((RequestManager) Wwwwwwwwwwwwwwwwwwwwww(str, str2)).IIll().IIllllllll().IIlllllll().IIllllll().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(new RequestListener<GlideUrl, Bitmap>() { // from class: me.tvspark.utils.ImageLoader.1
            @Override // com.bumptech.glide.request.RequestListener
            public final /* synthetic */ boolean Xxx() {
                if (ImgLoadCallback.this != null) {
                    ImgLoadCallback.this.onReady();
                    return false;
                }
                return false;
            }
        }).Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView);
    }

    public static void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(final Context context, String str, final ImageView imageView, String str2) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        if ((context instanceof BaseActivity) && ((BaseActivity) context).isFinishing()) {
            return;
        }
        Glide.Wwwwwwwwwwwwwwwwwwwwwwwwww(context).Wwwwwwwwwwwwwwwwwwwwwwwwwwwww((RequestManager) Wwwwwwwwwwwwwwwwwwwwww(str, str2)).IIll().IIllllllll().Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((GenericRequestBuilder) new SimpleTarget<Bitmap>() { // from class: me.tvspark.utils.ImageLoader.2
            @Override // com.bumptech.glide.request.target.Target
            public final /* synthetic */ void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(Object obj, GlideAnimation glideAnimation) {
                Bitmap bitmap = (Bitmap) obj;
                Blurry.Composer IIlllllllll = Blurry.IIlllllllll(context);
                IIlllllllll.Ch.radius = 10;
                IIlllllllll.Ch.Cn = 2;
                IIlllllllll.Ci = true;
                final Blurry.BitmapComposer bitmapComposer = new Blurry.BitmapComposer(IIlllllllll.context, bitmap, IIlllllllll.Ch, IIlllllllll.Ci, IIlllllllll.Cj);
                final ImageView imageView2 = imageView;
                bitmapComposer.Ch.width = bitmapComposer.gQ.getWidth();
                bitmapComposer.Ch.height = bitmapComposer.gQ.getHeight();
                if (bitmapComposer.Ci) {
                    final BlurTask blurTask = new BlurTask(imageView2.getContext(), bitmapComposer.gQ, bitmapComposer.Ch, new BlurTask.Callback() { // from class: jp.wasabeef.blurry.Blurry.BitmapComposer.1
                        @Override // jp.wasabeef.blurry.internal.BlurTask.Callback
                        public final void Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(BitmapDrawable bitmapDrawable) {
                            if (bitmapComposer.Cj != null) {
                                ImageComposer.ImageComposerListener unused = bitmapComposer.Cj;
                            } else {
                                imageView2.setImageDrawable(bitmapDrawable);
                            }
                        }
                    });
                    BlurTask.Cr.execute(new Runnable() { // from class: jp.wasabeef.blurry.internal.BlurTask.1
                        @Override // java.lang.Runnable
                        public void run() {
                            final BitmapDrawable bitmapDrawable = new BitmapDrawable(blurTask.Co, Blur.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww((Context) blurTask.Cp.get(), blurTask.gQ, blurTask.Ch));
                            if (blurTask.Cq != null) {
                                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: jp.wasabeef.blurry.internal.BlurTask.1.1
                                    {
                                        AnonymousClass1.this = this;
                                    }

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        blurTask.Cq.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(bitmapDrawable);
                                    }
                                });
                            }
                        }
                    });
                    return;
                }
                imageView2.setImageDrawable(new BitmapDrawable(bitmapComposer.context.getResources(), Blur.Wwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwwww(imageView2.getContext(), bitmapComposer.gQ, bitmapComposer.Ch)));
            }
        });
    }
}
