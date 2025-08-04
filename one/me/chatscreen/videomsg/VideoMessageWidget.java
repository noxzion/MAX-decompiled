package one.me.chatscreen.videomsg;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ScaleGestureDetector;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.a24;
import defpackage.a7f;
import defpackage.ac2;
import defpackage.c7f;
import defpackage.ck5;
import defpackage.dh4;
import defpackage.e4b;
import defpackage.ez3;
import defpackage.h6f;
import defpackage.i32;
import defpackage.iu1;
import defpackage.j2a;
import defpackage.j5f;
import defpackage.jg1;
import defpackage.k3b;
import defpackage.k5f;
import defpackage.k77;
import defpackage.khb;
import defpackage.kv1;
import defpackage.ljc;
import defpackage.m7c;
import defpackage.n0c;
import defpackage.nb7;
import defpackage.nc7;
import defpackage.nte;
import defpackage.ob7;
import defpackage.oo0;
import defpackage.opd;
import defpackage.r6f;
import defpackage.rl2;
import defpackage.s16;
import defpackage.sl2;
import defpackage.sy6;
import defpackage.t97;
import defpackage.u16;
import defpackage.udd;
import defpackage.urd;
import defpackage.v6f;
import defpackage.w6f;
import defpackage.wn6;
import defpackage.wua;
import defpackage.wx3;
import defpackage.x6f;
import defpackage.xs7;
import defpackage.yq4;
import defpackage.z6f;
import kotlin.Metadata;
import one.me.chatscreen.videomsg.VideoMessageWidget;
import one.me.sdk.arch.Widget;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lone/me/chatscreen/videomsg/VideoMessageWidget;", "Lone/me/sdk/arch/Widget;", "<init>", "()V", "chat-screen_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class VideoMessageWidget extends Widget {
    public static final /* synthetic */ k77[] y0 = {new khb(VideoMessageWidget.class, "cameraPreview", "getCameraPreview()Landroidx/camera/view/PreviewView;", 0), wn6.e(m7c.a, VideoMessageWidget.class, "torchButton", "getTorchButton()Landroid/widget/ImageView;", 0)};
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final sy6 a;
    public final t97 b;
    public final n0c c;
    public final n0c o;
    public ViewPropertyAnimator w0;
    public ScaleGestureDetector x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMessageWidget() {
        super(null, 0, 3, null);
        final int i = 0;
        this.a = new sy6(3, null);
        t97 t97Var = rl2.a;
        this.b = sl2.a.getAccessor().d(j5f.class);
        this.c = viewBinding(j2a.t);
        this.o = viewBinding(j2a.v);
        this.X = ez3.O(3, new opd(29));
        this.Y = ez3.O(3, new s16(this) { // from class: u6f
            public final /* synthetic */ VideoMessageWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                VideoMessageWidget videoMessageWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = VideoMessageWidget.y0;
                        return gq3.b(videoMessageWidget.getContext(), phc.O);
                    default:
                        k77[] k77VarArr2 = VideoMessageWidget.y0;
                        return gq3.b(videoMessageWidget.getContext(), phc.N);
                }
            }
        });
        final int i2 = 1;
        this.Z = ez3.O(3, new s16(this) { // from class: u6f
            public final /* synthetic */ VideoMessageWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                VideoMessageWidget videoMessageWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = VideoMessageWidget.y0;
                        return gq3.b(videoMessageWidget.getContext(), phc.O);
                    default:
                        k77[] k77VarArr2 = VideoMessageWidget.y0;
                        return gq3.b(videoMessageWidget.getContext(), phc.N);
                }
            }
        });
    }

    public static final void l0(VideoMessageWidget videoMessageWidget, FrameLayout frameLayout, int i, u16 u16Var) {
        videoMessageWidget.getClass();
        View imageView = new ImageView(frameLayout.getContext());
        float f = 40;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        layoutParams.gravity = 83;
        layoutParams.leftMargin = i;
        layoutParams.bottomMargin = a24.X(16 * dh4.c().getDisplayMetrics().density);
        imageView.setLayoutParams(layoutParams);
        int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
        imageView.setPadding(iX, iX, iX, iX);
        urd.B(new ac2(3, null, 9), imageView);
        u16Var.invoke(imageView);
        frameLayout.addView(imageView);
    }

    @Override // one.me.sdk.arch.Widget
    /* renamed from: getInsetsConfig, reason: from getter */
    public final sy6 getY0() {
        return this.a;
    }

    public final j5f m0() {
        return (j5f) this.b.getValue();
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context context = getContext();
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setLayoutParams(layoutParams);
        frameLayout.setOnTouchListener(w6f.b);
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        k3b k3bVar = new k3b(frameLayout.getContext());
        k3bVar.setId(j2a.t);
        float f = 328;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
        layoutParams2.gravity = 17;
        k3bVar.setLayoutParams(layoutParams2);
        k3bVar.setOnTouchListener(new jg1(6, this));
        k3bVar.setKeepScreenOn(true);
        k3bVar.setClipToOutline(true);
        k3bVar.setOutlineProvider(new i32(k3bVar, 7));
        frameLayout.addView(k3bVar);
        oo0 oo0Var = new oo0(frameLayout.getContext(), 0, 10.0f, false, false);
        oo0Var.i = new x6f(k3bVar, 0);
        oo0Var.j = new x6f(k3bVar, 1);
        frameLayout.setBackground(oo0Var);
        l0(this, frameLayout, a24.X(16 * dh4.c().getDisplayMetrics().density), new z6f(this, 0));
        l0(this, frameLayout, a24.X(72 * dh4.c().getDisplayMetrics().density), new z6f(this, 1));
        TextView textView = new TextView(frameLayout.getContext());
        textView.setId(j2a.u);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 81;
        layoutParams3.bottomMargin = a24.X(24 * dh4.c().getDisplayMetrics().density);
        textView.setLayoutParams(layoutParams3);
        textView.setGravity(17);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds((InsetDrawable) this.X.getValue(), (Drawable) null, (Drawable) null, (Drawable) null);
        nte.o.b(textView, yq4.b);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 6.0f);
        textView.setBackground(gradientDrawable);
        textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), a24.X(8 * dh4.c().getDisplayMetrics().density), textView.getPaddingBottom());
        textView.setVisibility(8);
        textView.setText("0:02,15");
        urd.B(new wua(this, null, 21, false), textView);
        frameLayout.addView(textView);
        return frameLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        r6f r6fVar = (r6f) m0();
        r6fVar.getClass();
        udd.q(r6f.class.getName(), "releaseAll videoMessage");
        iu1 iu1Var = r6fVar.J0;
        if (iu1Var != null) {
            iu1Var.b.d(nb7.ON_DESTROY);
        }
        r6fVar.J0 = null;
        r6fVar.F0.m(null, Boolean.FALSE);
        r6fVar.y0 = null;
        e4b e4bVar = r6fVar.Y;
        if (e4bVar != null) {
            e4bVar.f();
        }
        r6fVar.Y = null;
        r6fVar.A0 = null;
        r6fVar.z0 = null;
        r6fVar.w0 = null;
        k5f k5fVar = r6fVar.x0;
        if (k5fVar != null) {
            ((h6f) k5fVar.e).release();
        }
        r6fVar.x0 = null;
        r6fVar.K0.compareAndSet(true, false);
        ViewPropertyAnimator viewPropertyAnimator = this.w0;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        this.x0 = null;
    }

    @Override // one.me.sdk.arch.Widget
    public final void onViewCreated(View view) {
        this.x0 = new ScaleGestureDetector(getContext(), new v6f(this));
        xs7.E(getViewLifecycleScope(), null, null, new c7f(null, this), 3);
        nc7 viewLifecycleOwner = ((r6f) m0()).J0;
        if (viewLifecycleOwner == null) {
            viewLifecycleOwner = getViewLifecycleOwner();
        }
        ((k3b) this.c.T0(this, y0[0])).getPreviewStreamState().e(viewLifecycleOwner, new kv1(1, new ljc(12, this)));
        ez3.N(new ck5(wx3.e(((r6f) m0()).C0, getViewLifecycleOwner().R(), ob7.o), new a7f(null, this), 5), getViewLifecycleScope());
    }
}
