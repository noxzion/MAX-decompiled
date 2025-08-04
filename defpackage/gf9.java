package defpackage;

import android.R;
import android.content.Context;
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
public final class gf9 extends v2 implements lf9, xhe {
    public ImageButton A0;
    public VideoPlayerSeekBar B0;
    public VideoThumbnailView C0;
    public LayerDrawable D0;
    public final float[] X;
    public VideoView Y;
    public ImageButton Z;
    public final tg o;
    public ImageButton w0;
    public ImageView x0;
    public ImageButton y0;
    public ImageButton z0;

    public gf9(Context context, tg tgVar, float[] fArr) {
        super(context);
        this.o = tgVar;
        this.X = fArr;
        m(null, zrb.view_small_video_player);
    }

    public static StateListDrawable A(wce wceVar) {
        int i = wceVar.r;
        return swb.Q(swb.H(Integer.valueOf(i), null, null), swb.H(Integer.valueOf(n1g.c0(i, 0.8f)), null, null), null);
    }

    public static void B(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    @Override // defpackage.lf9
    public final void a(int i, int i2) {
        this.Y.d();
        VideoThumbnailView videoThumbnailView = this.C0;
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
        js.D(this.D0.findDrawableByLayerId(R.id.background), wceVarE.r);
        Drawable drawableFindDrawableByLayerId = this.D0.findDrawableByLayerId(R.id.progress);
        int i = wceVarE.t;
        js.D(drawableFindDrawableByLayerId, i);
        js.D(this.D0.findDrawableByLayerId(R.id.secondaryProgress), n1g.c0(i, 0.3f));
        ImageButton imageButton = this.Z;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageButton.setColorFilter(i, mode);
        this.w0.setColorFilter(i, mode);
        this.y0.setColorFilter(i, mode);
        this.z0.setColorFilter(i, mode);
        this.A0.setColorFilter(i, mode);
        this.Z.setBackground(A(wceVarE));
        this.w0.setBackground(A(wceVarE));
        this.y0.setBackground(A(wceVarE));
        this.z0.setBackground(A(wceVarE));
        this.A0.setBackground(A(wceVarE));
    }

    @Override // defpackage.lf9
    public final void d(p7f p7fVar) {
        tg tgVar = this.o;
        if (tgVar.h()) {
            kre kreVar = new kre();
            kreVar.T(new p75());
            kreVar.J(tgVar.a.b());
            kreVar.q(yqb.view_small_video_player__v_video);
            kreVar.q(yqb.view_small_video_player__iv_thumbnail);
            ire.a((ViewGroup) ((View) this.c), kreVar);
        }
        boolean z = p7fVar.a;
        boolean z2 = p7fVar.c;
        if (z) {
            if (z2) {
                this.w0.setVisibility(8);
                this.Z.setVisibility(8);
            } else if (p7fVar.b) {
                B(this.w0, true);
                this.Z.setVisibility(8);
            } else {
                this.w0.setVisibility(8);
                B(this.Z, true);
            }
            B(this.z0, true);
            if (p7fVar.d) {
                B(this.A0, true);
                this.y0.setVisibility(8);
            } else {
                this.A0.setVisibility(8);
                B(this.y0, true);
            }
        } else {
            this.w0.setVisibility(8);
            this.Z.setVisibility(8);
            this.A0.setVisibility(8);
            this.y0.setVisibility(8);
            this.z0.setVisibility(8);
        }
        B(this.x0, z2);
        if (p7fVar.g) {
            this.B0.setVisibility(8);
        } else {
            B(this.B0, true);
            VideoPlayerSeekBar videoPlayerSeekBar = this.B0;
            videoPlayerSeekBar.setMax((int) p7fVar.j);
            videoPlayerSeekBar.setProgress((int) p7fVar.k);
            this.B0.setSecondaryProgress((int) p7fVar.l);
        }
        n10 n10Var = p7fVar.o;
        Drawable drawable = p7fVar.p;
        if (drawable != null) {
            this.C0.n(n10Var, drawable);
            return;
        }
        Uri uri = p7fVar.q;
        if (uri != null) {
            this.C0.o(n10Var, uri);
        }
    }

    @Override // defpackage.lf9
    public final BitmapDrawable e() {
        return this.Y.getVideoScreenShot();
    }

    @Override // defpackage.v2
    public final void n() {
        float[] fArr = this.X;
        if (fArr != null) {
            ((RoundedRectFrameLayout) ((View) this.c)).setCornersRadii(fArr);
        }
        this.Y = (VideoView) ((View) this.c).findViewById(yqb.view_small_video_player__v_video);
        this.Z = (ImageButton) ((View) this.c).findViewById(yqb.view_small_video_player__ib_play);
        this.w0 = (ImageButton) ((View) this.c).findViewById(yqb.view_small_video_player__ib_pause);
        ImageView imageView = (ImageView) ((View) this.c).findViewById(yqb.view_small_video_player__progress);
        this.x0 = imageView;
        imageView.setImageDrawable(new u10(((View) this.c).getContext(), 0));
        this.B0 = (VideoPlayerSeekBar) ((View) this.c).findViewById(yqb.view_small_video_player__sb_seek);
        LayerDrawable layerDrawable = (LayerDrawable) ((Context) this.b).getResources().getDrawable(zhc.O0);
        this.D0 = layerDrawable;
        this.B0.setProgressDrawable(layerDrawable);
        this.y0 = (ImageButton) ((View) this.c).findViewById(yqb.view_small_video_player__ib_pip);
        this.z0 = (ImageButton) ((View) this.c).findViewById(yqb.view_small_video_player__ib_full_screen);
        this.A0 = (ImageButton) ((View) this.c).findViewById(yqb.view_small_video_player__ib_close);
        this.C0 = (VideoThumbnailView) ((View) this.c).findViewById(yqb.view_small_video_player__iv_thumbnail);
        final int i = 0;
        at7.i(this.Y, new j6(this) { // from class: ff9
            public final /* synthetic */ gf9 b;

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
                        this.b.o(new ai0(27));
                        break;
                    case 2:
                        this.b.o(new ai0(25));
                        break;
                    case 3:
                        this.b.o(new xe9(8));
                        break;
                    case 4:
                        this.b.o(new xe9(7));
                        break;
                    case 5:
                        this.b.o(new xe9(6));
                        break;
                    default:
                        this.b.o(new ai0(18));
                        break;
                }
            }
        });
        final int i2 = 1;
        at7.i(this.Z, new j6(this) { // from class: ff9
            public final /* synthetic */ gf9 b;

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
                        this.b.o(new ai0(27));
                        break;
                    case 2:
                        this.b.o(new ai0(25));
                        break;
                    case 3:
                        this.b.o(new xe9(8));
                        break;
                    case 4:
                        this.b.o(new xe9(7));
                        break;
                    case 5:
                        this.b.o(new xe9(6));
                        break;
                    default:
                        this.b.o(new ai0(18));
                        break;
                }
            }
        });
        final int i3 = 2;
        at7.i(this.w0, new j6(this) { // from class: ff9
            public final /* synthetic */ gf9 b;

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
                        this.b.o(new ai0(27));
                        break;
                    case 2:
                        this.b.o(new ai0(25));
                        break;
                    case 3:
                        this.b.o(new xe9(8));
                        break;
                    case 4:
                        this.b.o(new xe9(7));
                        break;
                    case 5:
                        this.b.o(new xe9(6));
                        break;
                    default:
                        this.b.o(new ai0(18));
                        break;
                }
            }
        });
        final int i4 = 3;
        at7.i(this.y0, new j6(this) { // from class: ff9
            public final /* synthetic */ gf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i4) {
                    case 0:
                        this.b.o(new ai0(18));
                        break;
                    case 1:
                        this.b.o(new ai0(27));
                        break;
                    case 2:
                        this.b.o(new ai0(25));
                        break;
                    case 3:
                        this.b.o(new xe9(8));
                        break;
                    case 4:
                        this.b.o(new xe9(7));
                        break;
                    case 5:
                        this.b.o(new xe9(6));
                        break;
                    default:
                        this.b.o(new ai0(18));
                        break;
                }
            }
        });
        final int i5 = 4;
        at7.i(this.z0, new j6(this) { // from class: ff9
            public final /* synthetic */ gf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i5) {
                    case 0:
                        this.b.o(new ai0(18));
                        break;
                    case 1:
                        this.b.o(new ai0(27));
                        break;
                    case 2:
                        this.b.o(new ai0(25));
                        break;
                    case 3:
                        this.b.o(new xe9(8));
                        break;
                    case 4:
                        this.b.o(new xe9(7));
                        break;
                    case 5:
                        this.b.o(new xe9(6));
                        break;
                    default:
                        this.b.o(new ai0(18));
                        break;
                }
            }
        });
        final int i6 = 5;
        at7.i(this.A0, new j6(this) { // from class: ff9
            public final /* synthetic */ gf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i6) {
                    case 0:
                        this.b.o(new ai0(18));
                        break;
                    case 1:
                        this.b.o(new ai0(27));
                        break;
                    case 2:
                        this.b.o(new ai0(25));
                        break;
                    case 3:
                        this.b.o(new xe9(8));
                        break;
                    case 4:
                        this.b.o(new xe9(7));
                        break;
                    case 5:
                        this.b.o(new xe9(6));
                        break;
                    default:
                        this.b.o(new ai0(18));
                        break;
                }
            }
        });
        final int i7 = 6;
        at7.i(this.C0, new j6(this) { // from class: ff9
            public final /* synthetic */ gf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i7) {
                    case 0:
                        this.b.o(new ai0(18));
                        break;
                    case 1:
                        this.b.o(new ai0(27));
                        break;
                    case 2:
                        this.b.o(new ai0(25));
                        break;
                    case 3:
                        this.b.o(new xe9(8));
                        break;
                    case 4:
                        this.b.o(new xe9(7));
                        break;
                    case 5:
                        this.b.o(new xe9(6));
                        break;
                    default:
                        this.b.o(new ai0(18));
                        break;
                }
            }
        });
        this.Y.setOnLongClickListener(new wk0(6, this));
        c();
    }

    @Override // defpackage.v2, defpackage.lf9
    public final void release() {
        this.Y.b();
    }
}
