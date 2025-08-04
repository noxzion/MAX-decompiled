package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import ru.ok.messages.video.widgets.LiveVideoPlaceHolderView;
import ru.ok.messages.video.widgets.PinchToZoomVideoViewWrapper;
import ru.ok.messages.video.widgets.VideoPlayerSeekBar;
import ru.ok.messages.video.widgets.VideoPlayerSeekBarPreview;
import ru.ok.messages.video.widgets.VideoView;
import ru.ok.messages.video.widgets.doubleTap.DoubleTapVideoViewWrapper;
import ru.ok.messages.views.widgets.VideoThumbnailView;

/* loaded from: classes2.dex */
public final class se9 extends v2 implements lf9, xhe, SeekBar.OnSeekBarChangeListener {
    public VideoThumbnailView A0;
    public TextView B0;
    public TextView C0;
    public ImageButton D0;
    public View E0;
    public View F0;
    public View G0;
    public LiveVideoPlaceHolderView H0;
    public p7f I0;
    public final bd X;
    public VideoView Y;
    public PinchToZoomVideoViewWrapper Z;
    public final tg o;
    public ImageButton w0;
    public ImageButton x0;
    public ImageView y0;
    public VideoPlayerSeekBarPreview z0;

    public se9(Context context, View view, tg tgVar, bd bdVar) {
        super(context);
        this.o = tgVar;
        this.X = bdVar;
        this.c = view;
        n();
    }

    public static void B(View view, boolean z) {
        if (z) {
            view.setVisibility(0);
        } else {
            view.setVisibility(8);
        }
    }

    public final void A(Rect rect) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.E0.getLayoutParams();
        marginLayoutParams.topMargin = rect.top;
        marginLayoutParams.bottomMargin = rect.bottom;
        this.E0.setLayoutParams(marginLayoutParams);
        View view = this.G0;
        view.setPadding(rect.left, view.getPaddingTop(), rect.right, this.G0.getPaddingBottom());
    }

    @Override // defpackage.lf9
    public final void a(int i, int i2) {
        this.Y.d();
        VideoThumbnailView videoThumbnailView = this.A0;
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
        Context context = (Context) this.b;
        wce wceVarE = fja.E(context);
        ImageButton imageButton = this.w0;
        int i = wceVarE.t;
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        imageButton.setColorFilter(i, mode);
        this.x0.setColorFilter(wceVarE.t, mode);
        ImageButton imageButton2 = this.w0;
        int i2 = wceVarE.r;
        imageButton2.setBackground(swb.Q(swb.H(Integer.valueOf(i2), null, null), swb.H(Integer.valueOf(n1g.c0(i2, 0.8f)), null, null), null));
        this.x0.setBackground(swb.Q(swb.H(Integer.valueOf(i2), null, null), swb.H(Integer.valueOf(n1g.c0(i2, 0.8f)), null, null), null));
        TextView textView = this.C0;
        int i3 = wceVarE.w;
        textView.setTextColor(i3);
        this.B0.setTextColor(i3);
        ImageButton imageButton3 = this.D0;
        o8f o8fVar = new o8f(js.q(eic.a, i3, context));
        o8fVar.x0 = new RectF();
        o8fVar.y0 = new Path();
        vl vlVar = vl.o;
        zg4 zg4VarB = zg4.b();
        o8fVar.X = zg4VarB;
        Paint paint = new Paint();
        o8fVar.Z = paint;
        paint.setColor(-16777216);
        paint.setTextSize(zg4VarB.G);
        paint.setStrokeWidth(zg4VarB.a);
        paint.setTypeface(o8f.z0);
        paint.setAntiAlias(true);
        Paint paint2 = new Paint();
        o8fVar.w0 = paint2;
        paint2.setColor(-1);
        paint2.setStyle(Paint.Style.FILL);
        paint2.setAntiAlias(true);
        imageButton3.setImageDrawable(o8fVar);
        this.D0.setBackground(wceVarE.a());
        this.z0.c();
        this.F0.setBackgroundColor(wceVarE.m);
    }

    @Override // defpackage.lf9
    public final void d(p7f p7fVar) {
        Drawable drawableB;
        this.I0 = p7fVar;
        tg tgVar = this.o;
        if (tgVar.h()) {
            kre kreVar = new kre();
            kreVar.T(new p75());
            kreVar.J(tgVar.a.b());
            kreVar.q(yqb.view_full_screen_video_player__v_video);
            kreVar.q(yqb.view_full_screen_video_player__iv_thumbnail);
            ire.a((ViewGroup) ((View) this.c), kreVar);
        }
        boolean z = p7fVar.a;
        boolean z2 = p7fVar.c;
        if (z) {
            B(this.E0, true);
            boolean z3 = p7fVar.i;
            boolean z4 = p7fVar.b;
            if (z2) {
                if (z4) {
                    B(this.x0, true);
                    this.w0.setVisibility(8);
                } else {
                    this.x0.setVisibility(8);
                    B(this.w0, !z3);
                }
                B(this.y0, true);
            } else {
                if (z4) {
                    B(this.x0, true);
                    this.w0.setVisibility(8);
                } else {
                    this.x0.setVisibility(8);
                    B(this.w0, !z3);
                }
                this.y0.setVisibility(8);
            }
            B(this.B0, true);
            if (p7fVar.g) {
                this.z0.setVisibility(8);
                int i = zhc.w0;
                TextView textView = this.B0;
                Context context = (Context) this.b;
                if (i != -1) {
                    try {
                        drawableB = gq3.b(context, i);
                    } catch (Resources.NotFoundException unused) {
                        textView.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                    }
                } else {
                    drawableB = null;
                }
                gp0.D(drawableB, null, null, null, textView);
                this.B0.setText(cic.l3);
                this.C0.setVisibility(8);
            } else {
                this.B0.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                B(this.z0, true);
                VideoPlayerSeekBar videoPlayerSeekBar = this.z0.b;
                long j = p7fVar.j;
                videoPlayerSeekBar.setMax((int) j);
                long j2 = p7fVar.k;
                videoPlayerSeekBar.setProgress((int) j2);
                this.z0.setSecondaryProgress(p7fVar.l);
                if (j >= 0) {
                    TextView textView2 = this.C0;
                    String[] strArr = dhe.b;
                    textView2.setText(d8.a(j));
                    this.C0.setVisibility(0);
                } else {
                    this.C0.setVisibility(8);
                }
                B(this.C0, true);
                TextView textView3 = this.B0;
                String[] strArr2 = dhe.b;
                textView3.setText(d8.a(j2));
                VideoPlayerSeekBarPreview videoPlayerSeekBarPreview = this.z0;
                int i2 = -this.B0.getWidth();
                int width = this.C0.getWidth();
                videoPlayerSeekBarPreview.G0 = i2;
                videoPlayerSeekBarPreview.H0 = width;
            }
            if (p7fVar.f) {
                B(this.D0, true);
                qjb qjbVar = p7fVar.m;
                String str = qjbVar != null ? qjbVar.a : null;
                o8f o8fVar = (o8f) this.D0.getDrawable();
                o8fVar.Y = str;
                if (!r1g.p(str)) {
                    int iMeasureText = r1g.p(o8fVar.Y) ? 0 : (int) o8fVar.Z.measureText(o8fVar.Y);
                    RectF rectF = o8fVar.x0;
                    int intrinsicWidth = o8fVar.getIntrinsicWidth() - iMeasureText;
                    zg4 zg4Var = o8fVar.X;
                    rectF.set(intrinsicWidth - zg4Var.b, (o8fVar.getIntrinsicHeight() - o8fVar.Z.getTextSize()) - zg4Var.d, o8fVar.getIntrinsicWidth(), o8fVar.getIntrinsicHeight() - zg4Var.b);
                    Path path = o8fVar.y0;
                    path.reset();
                    float f = rectF.left;
                    float f2 = zg4Var.b;
                    RectF rectF2 = new RectF(f - f2, rectF.top - f2, rectF.right + f2, rectF.bottom + f2);
                    float f3 = zg4Var.b;
                    path.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
                }
                o8fVar.invalidateSelf();
                this.D0.requestLayout();
            } else {
                this.D0.setVisibility(8);
            }
        } else {
            this.E0.setVisibility(8);
            B(this.y0, z2);
            this.w0.setVisibility(8);
            this.x0.setVisibility(8);
            this.z0.setVisibility(8);
            this.C0.setVisibility(8);
            this.B0.setVisibility(8);
            this.D0.setVisibility(8);
        }
        n10 n10Var = p7fVar.o;
        Drawable drawable = p7fVar.p;
        if (drawable != null) {
            this.A0.n(n10Var, drawable);
        } else {
            Uri uri = p7fVar.q;
            if (uri != null) {
                this.A0.o(n10Var, uri);
            }
        }
        u2f u2fVar = p7fVar.n;
        if (u2fVar != null) {
            this.z0.setVideoContent(u2fVar);
        }
        this.Y.setVisibility(p7fVar.s ? 0 : 4);
        this.Z.setEnabled(p7fVar.t);
        if (!p7fVar.h) {
            this.H0.setVisibility(8);
            return;
        }
        LiveVideoPlaceHolderView liveVideoPlaceHolderView = this.H0;
        liveVideoPlaceHolderView.P0 = n10Var;
        liveVideoPlaceHolderView.x();
        B(this.H0, true);
    }

    @Override // defpackage.lf9
    public final BitmapDrawable e() {
        return this.Y.getVideoScreenShot();
    }

    @Override // defpackage.v2
    public final void n() {
        this.Y = (VideoView) ((View) this.c).findViewById(yqb.view_full_screen_video_player__v_video);
        this.Z = (PinchToZoomVideoViewWrapper) ((View) this.c).findViewById(yqb.view_full_screen_video_player__pinch_to_zoom_v_video_wrapper);
        this.w0 = (ImageButton) ((View) this.c).findViewById(yqb.view_full_screen_video_player__btn_play);
        this.x0 = (ImageButton) ((View) this.c).findViewById(yqb.view_full_screen_video_player__btn_pause);
        ImageView imageView = (ImageView) ((View) this.c).findViewById(yqb.view_full_screen_video_player__progress);
        this.y0 = imageView;
        imageView.setImageDrawable(new u10(((View) this.c).getContext(), 0));
        this.z0 = (VideoPlayerSeekBarPreview) ((View) this.c).findViewById(yqb.view_video_player_controls__sb_seek_preview);
        this.A0 = (VideoThumbnailView) ((View) this.c).findViewById(yqb.view_full_screen_video_player__iv_thumbnail);
        this.B0 = (TextView) ((View) this.c).findViewById(yqb.view_video_player_controls__tv_time);
        this.C0 = (TextView) ((View) this.c).findViewById(yqb.view_video_player_controls__tv_duration);
        this.D0 = (ImageButton) ((View) this.c).findViewById(yqb.view_video_player_controls__btn_settings);
        this.E0 = ((View) this.c).findViewById(yqb.view_full_screen_video_player__controls);
        this.F0 = ((View) this.c).findViewById(yqb.view_video_player_controls__v_background);
        this.G0 = ((View) this.c).findViewById(yqb.view_video_player_controls__cl_content);
        this.H0 = (LiveVideoPlaceHolderView) ((View) this.c).findViewById(yqb.view_full_screen_video_player__live_placeholder);
        ((ViewGroup) this.E0).setClipChildren(false);
        ((ViewGroup) this.G0).setClipChildren(false);
        final int i = 0;
        at7.i(this.w0, new j6(this) { // from class: re9
            public final /* synthetic */ se9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i) {
                    case 0:
                        this.b.o(new ai0(27));
                        break;
                    case 1:
                        this.b.o(new ai0(25));
                        break;
                    default:
                        this.b.o(new ai0(26));
                        break;
                }
            }
        });
        final int i2 = 1;
        at7.i(this.x0, new j6(this) { // from class: re9
            public final /* synthetic */ se9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i2) {
                    case 0:
                        this.b.o(new ai0(27));
                        break;
                    case 1:
                        this.b.o(new ai0(25));
                        break;
                    default:
                        this.b.o(new ai0(26));
                        break;
                }
            }
        });
        final int i3 = 2;
        at7.i(this.D0, new j6(this) { // from class: re9
            public final /* synthetic */ se9 b;

            {
                this.b = this;
            }

            @Override // defpackage.j6
            public final void run() {
                switch (i3) {
                    case 0:
                        this.b.o(new ai0(27));
                        break;
                    case 1:
                        this.b.o(new ai0(25));
                        break;
                    default:
                        this.b.o(new ai0(26));
                        break;
                }
            }
        });
        this.z0.a.add(this);
        c();
        DoubleTapVideoViewWrapper doubleTapVideoViewWrapper = (DoubleTapVideoViewWrapper) ((View) this.c).findViewById(yqb.view_full_screen_video_player__double_tap_wrapper);
        tg tgVar = this.o;
        Context context = (Context) this.b;
        oe9 oe9Var = new oe9(context, doubleTapVideoViewWrapper, tgVar);
        me9 me9Var = new me9();
        me9Var.c = false;
        me9Var.a = 0;
        new id9(oe9Var, new ne9(me9Var), context, this.X).y0 = this;
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStartTrackingTouch(SeekBar seekBar) {
        o(new ai0(24));
    }

    @Override // android.widget.SeekBar.OnSeekBarChangeListener
    public final void onStopTrackingTouch(SeekBar seekBar) {
        o(new jv1(4, seekBar));
    }

    @Override // defpackage.v2, defpackage.lf9
    public final void release() {
        this.Y.b();
        PinchToZoomVideoViewWrapper pinchToZoomVideoViewWrapper = this.Z;
        pinchToZoomVideoViewWrapper.c = kva.b;
        pinchToZoomVideoViewWrapper.w0 = 1.0f;
    }
}
