package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import ru.ok.messages.media.trim.ActTrimVideo;
import ru.ok.messages.media.trim.FrgTrimVideo;
import ru.ok.messages.media.trim.rangeSeekBar.RangeSeekBarView;
import ru.ok.messages.video.widgets.VideoView;

/* loaded from: classes2.dex */
public final class jf9 extends v2 implements xhe, qx9, ge9 {
    public TextView A0;
    public TextView B0;
    public RangeSeekBarView C0;
    public ViewGroup D0;
    public TextView E0;
    public AppCompatImageButton F0;
    public AppCompatImageButton G0;
    public ProgressBar H0;
    public wce I0;
    public final mn X;
    public final FrgTrimVideo Y;
    public final tg Z;
    public final FrgTrimVideo o;
    public mif w0;
    public VideoView x0;
    public ImageButton y0;
    public ImageButton z0;

    public jf9(Context context, ViewGroup viewGroup, FrgTrimVideo frgTrimVideo, mn mnVar, FrgTrimVideo frgTrimVideo2, tg tgVar) {
        super(context);
        this.o = frgTrimVideo;
        this.X = mnVar;
        this.Y = frgTrimVideo2;
        this.Z = tgVar;
        m(viewGroup, zrb.cl_trim_video);
    }

    public final void A(long j, long j2, long j3, long j4) {
        RangeSeekBarView rangeSeekBarView = this.C0;
        rangeSeekBarView.I0 = j4;
        rangeSeekBarView.M0 = this.o;
        float f = j4;
        rangeSeekBarView.H0 = j / f;
        rangeSeekBarView.F0 = j2 / f;
        rangeSeekBarView.G0 = j3 / f;
        rangeSeekBarView.D0 = 1000.0f / f;
        rangeSeekBarView.E0 = 1.0f;
        rangeSeekBarView.J0 = true;
        RangeSeekBarView.V0 = 1.0f;
        RangeSeekBarView.W0 = 1.0f;
        rangeSeekBarView.invalidate();
        TextView textView = this.A0;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        textView.setText(xs7.q(timeUnit.toSeconds(j2)));
        this.B0.setText(xs7.q(timeUnit.toSeconds(j3)));
    }

    public final void B(boolean z) {
        if (z) {
            this.E0.setAlpha(1.0f);
            this.E0.setBackground(this.I0.a());
        } else {
            this.E0.setAlpha(0.3f);
            this.E0.setBackground(null);
        }
    }

    public final void C(boolean z, boolean z2) {
        tg tgVar = this.Z;
        if (z) {
            tgVar.j((Toolbar) this.w0.b);
            tgVar.j(this.D0);
        } else {
            tgVar.g((Toolbar) this.w0.b);
            tgVar.g(this.D0);
        }
        FrgTrimVideo frgTrimVideo = this.Y;
        if (z) {
            if (frgTrimVideo.c0() != null) {
                ((ActTrimVideo) frgTrimVideo.c0()).g0(null);
            }
        } else if (frgTrimVideo.c0() != null) {
            ((ActTrimVideo) frgTrimVideo.c0()).b0(null);
        }
        if (!z2) {
            if (z) {
                tgVar.j(this.y0);
            }
        } else if (z) {
            tgVar.j(this.z0);
        } else {
            tgVar.g(this.z0);
        }
    }

    @Override // defpackage.xhe
    public final void c() {
        String strI0;
        if (((View) this.c) == null) {
            return;
        }
        r7e r7eVar = wce.a0;
        wce wceVarE = fja.E((Context) this.b);
        this.I0 = wceVarE;
        ((View) this.c).setBackgroundColor(wceVarE.m);
        View view = (View) this.c;
        wce wceVar = this.I0;
        Toolbar toolbar = (Toolbar) view.findViewById(yqb.trim_video__toolbar);
        int i = zg4.b().p;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) toolbar.getLayoutParams();
        if (marginLayoutParams.topMargin != i) {
            marginLayoutParams.topMargin = i;
            toolbar.setLayoutParams(marginLayoutParams);
        }
        ci9 ci9Var = new ci9(this.X, toolbar);
        ci9Var.c = wceVar;
        mif mifVar = new mif(ci9Var);
        this.w0 = mifVar;
        Toolbar toolbar2 = (Toolbar) mifVar.b;
        if (toolbar2 != null) {
            toolbar2.setNavigationIcon((Drawable) null);
        }
        mif mifVar2 = this.w0;
        int i2 = cic.a3;
        mn mnVar = (mn) mifVar2.a;
        if (i2 == 0) {
            mnVar.getClass();
            strI0 = "";
        } else if (((WeakReference) mnVar.c).get() != null) {
            strI0 = ((im) ((WeakReference) mnVar.c).get()).getString(i2);
        } else {
            WeakReference weakReference = (WeakReference) mnVar.b;
            if (weakReference.get() == null) {
                throw new IllegalStateException("ContextWeakWrapper should have Activity or Fragment");
            }
            strI0 = ((a) weakReference.get()).i0(i2);
        }
        TextView textView = (TextView) mifVar2.o;
        if (textView != null && i2 != -1) {
            textView.setText(strI0);
        }
        mif mifVar3 = this.w0;
        View view2 = (View) mifVar3.Y;
        if (view2 != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view2.getLayoutParams();
            layoutParams.gravity = 17;
            ((View) mifVar3.Y).setLayoutParams(layoutParams);
        } else {
            TextView textView2 = (TextView) mifVar3.o;
            if (textView2 != null) {
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView2.getLayoutParams();
                layoutParams2.gravity = 17;
                ((TextView) mifVar3.o).setLayoutParams(layoutParams2);
            }
        }
        TextView textView3 = (TextView) mifVar3.X;
        if (textView3 != null) {
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) textView3.getLayoutParams();
            layoutParams3.gravity = 17;
            ((TextView) mifVar3.X).setLayoutParams(layoutParams3);
        }
        this.y0.setColorFilter(this.I0.t);
        this.z0.setColorFilter(this.I0.t);
        ImageButton imageButton = this.y0;
        wce wceVar2 = this.I0;
        imageButton.setBackground(swb.Q(swb.H(Integer.valueOf(wceVar2.r), null, null), swb.H(Integer.valueOf(n1g.c0(wceVar2.r, 0.8f)), null, null), null));
        ImageButton imageButton2 = this.z0;
        wce wceVar3 = this.I0;
        imageButton2.setBackground(swb.Q(swb.H(Integer.valueOf(wceVar3.r), null, null), swb.H(Integer.valueOf(n1g.c0(wceVar3.r, 0.8f)), null, null), null));
        this.A0.setTextColor(this.I0.M);
        this.B0.setTextColor(this.I0.M);
        um4.g(this.F0.getDrawable(), this.I0.w);
        um4.g(this.G0.getDrawable(), this.I0.k);
        this.F0.setBackground(this.I0.a());
        this.G0.setBackground(this.I0.a());
        this.E0.setTextColor(this.I0.w);
        if (this.E0.getAlpha() == 1.0f) {
            this.E0.setBackground(this.I0.a());
        }
        this.E0.setBackground(this.I0.a());
        this.D0.setBackgroundColor(this.I0.m);
        um4.g(this.H0.getIndeterminateDrawable(), this.I0.k);
    }

    @Override // defpackage.v2
    public final void n() {
        ImageButton imageButton = (ImageButton) ((View) this.c).findViewById(yqb.trim_video__btn_play);
        this.y0 = imageButton;
        final int i = 0;
        at7.i(imageButton, new j6(this) { // from class: if9
            public final /* synthetic */ jf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i) {
                    case 0:
                        this.b.o(new xe9(14));
                        break;
                    case 1:
                        this.b.o(new xe9(11));
                        break;
                    case 2:
                        this.b.o(new xe9(13));
                        break;
                    case 3:
                        this.b.o(new xe9(12));
                        break;
                    case 4:
                        this.b.o(new xe9(10));
                        break;
                    default:
                        this.b.o(new xe9(9));
                        break;
                }
            }
        });
        ImageButton imageButton2 = (ImageButton) ((View) this.c).findViewById(yqb.trim_video__btn_pause);
        this.z0 = imageButton2;
        final int i2 = 1;
        at7.i(imageButton2, new j6(this) { // from class: if9
            public final /* synthetic */ jf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.o(new xe9(14));
                        break;
                    case 1:
                        this.b.o(new xe9(11));
                        break;
                    case 2:
                        this.b.o(new xe9(13));
                        break;
                    case 3:
                        this.b.o(new xe9(12));
                        break;
                    case 4:
                        this.b.o(new xe9(10));
                        break;
                    default:
                        this.b.o(new xe9(9));
                        break;
                }
            }
        });
        RangeSeekBarView rangeSeekBarView = (RangeSeekBarView) ((View) this.c).findViewById(yqb.trim_video__range_seek_bar_view);
        this.C0 = rangeSeekBarView;
        rangeSeekBarView.setOnChangeRangeSeekBarListener(this);
        this.A0 = (TextView) ((View) this.c).findViewById(yqb.trim_video__startTime);
        this.B0 = (TextView) ((View) this.c).findViewById(yqb.trim_video__endTime);
        AppCompatImageButton appCompatImageButton = (AppCompatImageButton) ((View) this.c).findViewById(yqb.trim_video__close);
        this.F0 = appCompatImageButton;
        final int i3 = 2;
        at7.i(appCompatImageButton, new j6(this) { // from class: if9
            public final /* synthetic */ jf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i3) {
                    case 0:
                        this.b.o(new xe9(14));
                        break;
                    case 1:
                        this.b.o(new xe9(11));
                        break;
                    case 2:
                        this.b.o(new xe9(13));
                        break;
                    case 3:
                        this.b.o(new xe9(12));
                        break;
                    case 4:
                        this.b.o(new xe9(10));
                        break;
                    default:
                        this.b.o(new xe9(9));
                        break;
                }
            }
        });
        TextView textView = (TextView) ((View) this.c).findViewById(yqb.trim_video__reset);
        this.E0 = textView;
        final int i4 = 3;
        at7.i(textView, new j6(this) { // from class: if9
            public final /* synthetic */ jf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i4) {
                    case 0:
                        this.b.o(new xe9(14));
                        break;
                    case 1:
                        this.b.o(new xe9(11));
                        break;
                    case 2:
                        this.b.o(new xe9(13));
                        break;
                    case 3:
                        this.b.o(new xe9(12));
                        break;
                    case 4:
                        this.b.o(new xe9(10));
                        break;
                    default:
                        this.b.o(new xe9(9));
                        break;
                }
            }
        });
        AppCompatImageButton appCompatImageButton2 = (AppCompatImageButton) ((View) this.c).findViewById(yqb.trim_video__apply);
        this.G0 = appCompatImageButton2;
        final int i5 = 4;
        at7.i(appCompatImageButton2, new j6(this) { // from class: if9
            public final /* synthetic */ jf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i5) {
                    case 0:
                        this.b.o(new xe9(14));
                        break;
                    case 1:
                        this.b.o(new xe9(11));
                        break;
                    case 2:
                        this.b.o(new xe9(13));
                        break;
                    case 3:
                        this.b.o(new xe9(12));
                        break;
                    case 4:
                        this.b.o(new xe9(10));
                        break;
                    default:
                        this.b.o(new xe9(9));
                        break;
                }
            }
        });
        this.H0 = (ProgressBar) ((View) this.c).findViewById(yqb.trim_video__apply_progress);
        this.D0 = (ViewGroup) ((View) this.c).findViewById(yqb.trim_video__bottom_group);
        VideoView videoView = (VideoView) ((View) this.c).findViewById(yqb.trim_video__view_video);
        this.x0 = videoView;
        final int i6 = 5;
        at7.i(videoView, new j6(this) { // from class: if9
            public final /* synthetic */ jf9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i6) {
                    case 0:
                        this.b.o(new xe9(14));
                        break;
                    case 1:
                        this.b.o(new xe9(11));
                        break;
                    case 2:
                        this.b.o(new xe9(13));
                        break;
                    case 3:
                        this.b.o(new xe9(12));
                        break;
                    case 4:
                        this.b.o(new xe9(10));
                        break;
                    default:
                        this.b.o(new xe9(9));
                        break;
                }
            }
        });
        c();
        ViewGroup viewGroup = this.D0;
        ss8 ss8Var = new ss8(10, this);
        WeakHashMap weakHashMap = eaf.a;
        t9f.u(viewGroup, ss8Var);
        r9f.c(this.D0);
    }

    @Override // defpackage.v2
    public final void t(Object obj) {
        de9 de9Var = (de9) obj;
        super.t(de9Var);
        this.x0.a(de9Var);
    }
}
