package defpackage;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import ru.ok.messages.video.widgets.VideoPlayerSeekBar;
import ru.ok.messages.video.widgets.VideoView;
import ru.ok.messages.views.widgets.VideoThumbnailView;
import ru.ok.utils.widgets.RoundedRectFrameLayout;

/* loaded from: classes2.dex */
public final class ie9 extends v2 implements lf9, xhe {
    public final float[] X;
    public VideoView Y;
    public VideoPlayerSeekBar Z;
    public final tg o;
    public VideoThumbnailView w0;
    public ImageButton x0;
    public ImageView y0;
    public LayerDrawable z0;

    public ie9(Context context, tg tgVar, float[] fArr) {
        super(context);
        this.o = tgVar;
        this.X = fArr;
        m(null, zrb.view_auto_play_video_player);
    }

    public static void A(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    @Override // defpackage.lf9
    public final void a(int i, int i2) {
        this.Y.d();
        VideoThumbnailView videoThumbnailView = this.w0;
        videoThumbnailView.D0 = i;
        videoThumbnailView.E0 = i2;
        videoThumbnailView.requestLayout();
    }

    @Override // defpackage.lf9
    public final void b(a9f a9fVar) {
        this.Y.a(a9fVar);
    }

    @Override // defpackage.xhe
    public final void c() {
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E((Context) this.b);
        js.D(this.z0.findDrawableByLayerId(R.id.background), wceVarE.r);
        Drawable drawableFindDrawableByLayerId = this.z0.findDrawableByLayerId(R.id.progress);
        int i = wceVarE.t;
        js.D(drawableFindDrawableByLayerId, i);
        js.D(this.z0.findDrawableByLayerId(R.id.secondaryProgress), n1g.c0(i, 0.3f));
        this.x0.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        ImageButton imageButton = this.x0;
        int i2 = wceVarE.r;
        imageButton.setBackground(swb.Q(swb.H(Integer.valueOf(i2), null, null), swb.H(Integer.valueOf(n1g.c0(i2, 0.8f)), null, null), null));
    }

    @Override // defpackage.lf9
    public final void d(p7f p7fVar) {
        tg tgVar = this.o;
        if (tgVar.h()) {
            kre kreVar = new kre();
            kreVar.T(new p75());
            kreVar.J(tgVar.a.b());
            kreVar.q(yqb.view_auto_play_video_player__v_video);
            kreVar.q(yqb.view_auto_play_video_player__iv_thumbnail);
            ire.a((ViewGroup) ((View) this.c), kreVar);
        }
        A(this.y0, p7fVar.c);
        if (p7fVar.g) {
            this.Z.setVisibility(8);
        } else {
            A(this.Z, true);
            VideoPlayerSeekBar videoPlayerSeekBar = this.Z;
            videoPlayerSeekBar.setMax((int) p7fVar.j);
            videoPlayerSeekBar.setProgress((int) p7fVar.k);
            this.Z.setSecondaryProgress((int) p7fVar.l);
        }
        VideoPlayerSeekBar videoPlayerSeekBar2 = this.Z;
        boolean z = p7fVar.b;
        A(videoPlayerSeekBar2, z);
        if (p7fVar.r) {
            this.x0.setVisibility(8);
        } else {
            this.x0.setSelected(p7fVar.e);
            A(this.x0, z);
        }
        n10 n10Var = p7fVar.o;
        Drawable drawable = p7fVar.p;
        if (drawable != null) {
            this.w0.n(n10Var, drawable);
            return;
        }
        Uri uri = p7fVar.q;
        if (uri != null) {
            this.w0.o(n10Var, uri);
        }
    }

    @Override // defpackage.lf9
    public final BitmapDrawable e() {
        return this.Y.getVideoScreenShot();
    }

    @Override // defpackage.v2
    public final void n() throws Resources.NotFoundException {
        float[] fArr = this.X;
        if (fArr != null) {
            ((RoundedRectFrameLayout) ((View) this.c)).setCornersRadii(fArr);
        }
        this.Y = (VideoView) ((View) this.c).findViewById(yqb.view_auto_play_video_player__v_video);
        this.Z = (VideoPlayerSeekBar) ((View) this.c).findViewById(yqb.view_auto_play_video_player__sb_seek);
        this.z0 = (LayerDrawable) ((Context) this.b).getResources().getDrawable(zhc.O0);
        this.w0 = (VideoThumbnailView) ((View) this.c).findViewById(yqb.view_auto_play_video_player__iv_thumbnail);
        ImageButton imageButton = (ImageButton) ((View) this.c).findViewById(yqb.view_auto_play_video_player__ib_sound);
        this.x0 = imageButton;
        Drawable drawable = ((View) this.c).getResources().getDrawable(zhc.g0);
        Drawable drawable2 = ((View) this.c).getResources().getDrawable(zhc.i0);
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{R.attr.state_selected}, drawable2);
        stateListDrawable.addState(new int[0], drawable);
        imageButton.setImageDrawable(stateListDrawable);
        ImageView imageView = (ImageView) ((View) this.c).findViewById(yqb.view_auto_play_video_player__progress);
        this.y0 = imageView;
        imageView.setImageDrawable(new u10(((View) this.c).getContext(), 0));
        final int i = 0;
        at7.i(this.Y, new j6(this) { // from class: he9
            public final /* synthetic */ ie9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i) {
                    case 0:
                        this.b.o(new ai0(18));
                        break;
                    case 1:
                        this.b.o(new ai0(18));
                        break;
                    default:
                        this.b.o(new ai0(20));
                        break;
                }
            }
        });
        final int i2 = 1;
        at7.i(this.w0, new j6(this) { // from class: he9
            public final /* synthetic */ ie9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.o(new ai0(18));
                        break;
                    case 1:
                        this.b.o(new ai0(18));
                        break;
                    default:
                        this.b.o(new ai0(20));
                        break;
                }
            }
        });
        final int i3 = 2;
        at7.i(this.x0, new j6(this) { // from class: he9
            public final /* synthetic */ ie9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i3) {
                    case 0:
                        this.b.o(new ai0(18));
                        break;
                    case 1:
                        this.b.o(new ai0(18));
                        break;
                    default:
                        this.b.o(new ai0(20));
                        break;
                }
            }
        });
        this.Y.setOnLongClickListener(new wk0(4, this));
        c();
    }

    @Override // defpackage.v2, defpackage.lf9
    public final void release() {
        this.Y.b();
    }
}
