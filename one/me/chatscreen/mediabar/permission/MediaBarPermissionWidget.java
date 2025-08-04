package one.me.chatscreen.mediabar.permission;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import defpackage.gz7;
import defpackage.ib7;
import defpackage.jrf;
import defpackage.js5;
import defpackage.k2a;
import defpackage.k77;
import defpackage.khb;
import defpackage.m7c;
import defpackage.n7c;
import defpackage.nl0;
import defpackage.os1;
import defpackage.qna;
import defpackage.rna;
import defpackage.s16;
import defpackage.t97;
import defpackage.wn6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import one.me.chatscreen.mediabar.permission.MediaBarPermissionWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.tamtam.android.widgets.quickcamera.CameraxCameraApiView;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006¨\u0006\u0007"}, d2 = {"Lone/me/chatscreen/mediabar/permission/MediaBarPermissionWidget;", "Lone/me/sdk/arch/Widget;", "Landroid/os/Bundle;", "args", "<init>", "(Landroid/os/Bundle;)V", "()V", "chat-screen_release"}, k = 1, mv = {2, 0, 0})
@SuppressLint({"ValidController"})
/* loaded from: classes.dex */
public final class MediaBarPermissionWidget extends Widget {
    public static final /* synthetic */ k77[] Z;
    public final nl0 X;
    public final nl0 Y;
    public final t97 a;
    public final t97 b;
    public final nl0 c;
    public final nl0 o;

    static {
        khb khbVar = new khb(MediaBarPermissionWidget.class, "noCameraPermissionContent", "getNoCameraPermissionContent()Landroid/widget/LinearLayout;", 0);
        n7c n7cVar = m7c.a;
        Z = new k77[]{khbVar, wn6.e(n7cVar, MediaBarPermissionWidget.class, "cameraContent", "getCameraContent()Landroid/widget/FrameLayout;", 0), wn6.f(MediaBarPermissionWidget.class, "permissionContent", "getPermissionContent()Landroid/widget/LinearLayout;", 0, n7cVar)};
    }

    public MediaBarPermissionWidget(Bundle bundle) {
        super(bundle, 0, 2, null);
        this.a = rna.a.b();
        this.b = createViewModelLazy(gz7.class, new js5(14, new ib7(13)));
        final int i = 0;
        this.c = binding(new s16(this) { // from class: hz7
            public final /* synthetic */ MediaBarPermissionWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i2 = 0;
                int i3 = 20;
                int i4 = 17;
                int i5 = 16;
                Continuation continuation = null;
                int i6 = 1;
                MediaBarPermissionWidget mediaBarPermissionWidget = this.b;
                switch (i) {
                    case 0:
                        k77[] k77VarArr = MediaBarPermissionWidget.Z;
                        LinearLayout linearLayout = new LinearLayout(mediaBarPermissionWidget.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setVerticalGravity(16);
                        linearLayout.setHorizontalGravity(1);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        float f = 4;
                        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(24 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        linearLayout.setLayoutParams(layoutParams);
                        Drawable drawableB = gq3.b(linearLayout.getContext(), i2a.e);
                        AppCompatImageView appCompatImageView = new AppCompatImageView(linearLayout.getContext(), null);
                        appCompatImageView.setImageDrawable(drawableB);
                        AppCompatTextView appCompatTextView = new AppCompatTextView(linearLayout.getContext(), null);
                        appCompatTextView.setText(k2a.M);
                        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), a24.X(10 * dh4.c().getDisplayMetrics().density), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
                        nte.B.b(appCompatTextView, yq4.b);
                        urd.B(new c3(drawableB, appCompatTextView, continuation, i5), linearLayout);
                        linearLayout.addView(appCompatImageView);
                        linearLayout.addView(appCompatTextView);
                        a24.Z(linearLayout, 300L, new iz7(mediaBarPermissionWidget, i2));
                        return linearLayout;
                    case 1:
                        k77[] k77VarArr2 = MediaBarPermissionWidget.Z;
                        CameraxCameraApiView cameraxCameraApiView = new CameraxCameraApiView(mediaBarPermissionWidget.getContext(), null, 14);
                        cameraxCameraApiView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        cameraxCameraApiView.e();
                        return cameraxCameraApiView;
                    case 2:
                        k77[] k77VarArr3 = MediaBarPermissionWidget.Z;
                        FrameLayout frameLayout = new FrameLayout(mediaBarPermissionWidget.getContext());
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a24.X(138 * dh4.c().getDisplayMetrics().density));
                        float f2 = 12;
                        layoutParams2.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density));
                        frameLayout.setLayoutParams(layoutParams2);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 12.0f);
                        frameLayout.setBackground(gradientDrawable);
                        frameLayout.setClipToOutline(true);
                        urd.B(new z9(gradientDrawable, continuation, i3), frameLayout);
                        e07.B(new ck5(((gz7) mediaBarPermissionWidget.b.getValue()).c, new jz7(mediaBarPermissionWidget, frameLayout, null), 5), mediaBarPermissionWidget.getViewLifecycleScope());
                        return frameLayout;
                    default:
                        k77[] k77VarArr4 = MediaBarPermissionWidget.Z;
                        LinearLayout linearLayout2 = new LinearLayout(mediaBarPermissionWidget.getContext());
                        linearLayout2.setOrientation(1);
                        linearLayout2.setVerticalGravity(16);
                        linearLayout2.setHorizontalGravity(1);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, a24.X(166 * dh4.c().getDisplayMetrics().density));
                        float f3 = 20;
                        float f4 = 0;
                        layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                        linearLayout2.setLayoutParams(layoutParams3);
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(linearLayout2.getContext(), null);
                        appCompatTextView2.setText(k2a.S);
                        nte.n.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setGravity(17);
                        AppCompatTextView appCompatTextView3 = new AppCompatTextView(linearLayout2.getContext(), null);
                        appCompatTextView3.setText(k2a.R);
                        nte.r.b(appCompatTextView3, yq4.b);
                        appCompatTextView3.setPadding(appCompatTextView3.getPaddingLeft(), a24.X(4 * dh4.c().getDisplayMetrics().density), appCompatTextView3.getPaddingRight(), a24.X(16 * dh4.c().getDisplayMetrics().density));
                        appCompatTextView3.setGravity(17);
                        OneMeButton oneMeButton = new OneMeButton(linearLayout2.getContext(), null);
                        oneMeButton.setText(k2a.L);
                        oneMeButton.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        a24.Z(oneMeButton, 300L, new iz7(mediaBarPermissionWidget, i6));
                        urd.B(new c3(appCompatTextView2, appCompatTextView3, continuation, i4), linearLayout2);
                        linearLayout2.addView(appCompatTextView2);
                        linearLayout2.addView(appCompatTextView3);
                        linearLayout2.addView(oneMeButton);
                        return linearLayout2;
                }
            }
        });
        final int i2 = 1;
        this.o = binding(new s16(this) { // from class: hz7
            public final /* synthetic */ MediaBarPermissionWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 0;
                int i3 = 20;
                int i4 = 17;
                int i5 = 16;
                Continuation continuation = null;
                int i6 = 1;
                MediaBarPermissionWidget mediaBarPermissionWidget = this.b;
                switch (i2) {
                    case 0:
                        k77[] k77VarArr = MediaBarPermissionWidget.Z;
                        LinearLayout linearLayout = new LinearLayout(mediaBarPermissionWidget.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setVerticalGravity(16);
                        linearLayout.setHorizontalGravity(1);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        float f = 4;
                        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(24 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        linearLayout.setLayoutParams(layoutParams);
                        Drawable drawableB = gq3.b(linearLayout.getContext(), i2a.e);
                        AppCompatImageView appCompatImageView = new AppCompatImageView(linearLayout.getContext(), null);
                        appCompatImageView.setImageDrawable(drawableB);
                        AppCompatTextView appCompatTextView = new AppCompatTextView(linearLayout.getContext(), null);
                        appCompatTextView.setText(k2a.M);
                        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), a24.X(10 * dh4.c().getDisplayMetrics().density), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
                        nte.B.b(appCompatTextView, yq4.b);
                        urd.B(new c3(drawableB, appCompatTextView, continuation, i5), linearLayout);
                        linearLayout.addView(appCompatImageView);
                        linearLayout.addView(appCompatTextView);
                        a24.Z(linearLayout, 300L, new iz7(mediaBarPermissionWidget, i22));
                        return linearLayout;
                    case 1:
                        k77[] k77VarArr2 = MediaBarPermissionWidget.Z;
                        CameraxCameraApiView cameraxCameraApiView = new CameraxCameraApiView(mediaBarPermissionWidget.getContext(), null, 14);
                        cameraxCameraApiView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        cameraxCameraApiView.e();
                        return cameraxCameraApiView;
                    case 2:
                        k77[] k77VarArr3 = MediaBarPermissionWidget.Z;
                        FrameLayout frameLayout = new FrameLayout(mediaBarPermissionWidget.getContext());
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a24.X(138 * dh4.c().getDisplayMetrics().density));
                        float f2 = 12;
                        layoutParams2.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density));
                        frameLayout.setLayoutParams(layoutParams2);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 12.0f);
                        frameLayout.setBackground(gradientDrawable);
                        frameLayout.setClipToOutline(true);
                        urd.B(new z9(gradientDrawable, continuation, i3), frameLayout);
                        e07.B(new ck5(((gz7) mediaBarPermissionWidget.b.getValue()).c, new jz7(mediaBarPermissionWidget, frameLayout, null), 5), mediaBarPermissionWidget.getViewLifecycleScope());
                        return frameLayout;
                    default:
                        k77[] k77VarArr4 = MediaBarPermissionWidget.Z;
                        LinearLayout linearLayout2 = new LinearLayout(mediaBarPermissionWidget.getContext());
                        linearLayout2.setOrientation(1);
                        linearLayout2.setVerticalGravity(16);
                        linearLayout2.setHorizontalGravity(1);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, a24.X(166 * dh4.c().getDisplayMetrics().density));
                        float f3 = 20;
                        float f4 = 0;
                        layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                        linearLayout2.setLayoutParams(layoutParams3);
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(linearLayout2.getContext(), null);
                        appCompatTextView2.setText(k2a.S);
                        nte.n.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setGravity(17);
                        AppCompatTextView appCompatTextView3 = new AppCompatTextView(linearLayout2.getContext(), null);
                        appCompatTextView3.setText(k2a.R);
                        nte.r.b(appCompatTextView3, yq4.b);
                        appCompatTextView3.setPadding(appCompatTextView3.getPaddingLeft(), a24.X(4 * dh4.c().getDisplayMetrics().density), appCompatTextView3.getPaddingRight(), a24.X(16 * dh4.c().getDisplayMetrics().density));
                        appCompatTextView3.setGravity(17);
                        OneMeButton oneMeButton = new OneMeButton(linearLayout2.getContext(), null);
                        oneMeButton.setText(k2a.L);
                        oneMeButton.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        a24.Z(oneMeButton, 300L, new iz7(mediaBarPermissionWidget, i6));
                        urd.B(new c3(appCompatTextView2, appCompatTextView3, continuation, i4), linearLayout2);
                        linearLayout2.addView(appCompatTextView2);
                        linearLayout2.addView(appCompatTextView3);
                        linearLayout2.addView(oneMeButton);
                        return linearLayout2;
                }
            }
        });
        final int i3 = 2;
        this.X = binding(new s16(this) { // from class: hz7
            public final /* synthetic */ MediaBarPermissionWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 0;
                int i32 = 20;
                int i4 = 17;
                int i5 = 16;
                Continuation continuation = null;
                int i6 = 1;
                MediaBarPermissionWidget mediaBarPermissionWidget = this.b;
                switch (i3) {
                    case 0:
                        k77[] k77VarArr = MediaBarPermissionWidget.Z;
                        LinearLayout linearLayout = new LinearLayout(mediaBarPermissionWidget.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setVerticalGravity(16);
                        linearLayout.setHorizontalGravity(1);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        float f = 4;
                        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(24 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        linearLayout.setLayoutParams(layoutParams);
                        Drawable drawableB = gq3.b(linearLayout.getContext(), i2a.e);
                        AppCompatImageView appCompatImageView = new AppCompatImageView(linearLayout.getContext(), null);
                        appCompatImageView.setImageDrawable(drawableB);
                        AppCompatTextView appCompatTextView = new AppCompatTextView(linearLayout.getContext(), null);
                        appCompatTextView.setText(k2a.M);
                        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), a24.X(10 * dh4.c().getDisplayMetrics().density), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
                        nte.B.b(appCompatTextView, yq4.b);
                        urd.B(new c3(drawableB, appCompatTextView, continuation, i5), linearLayout);
                        linearLayout.addView(appCompatImageView);
                        linearLayout.addView(appCompatTextView);
                        a24.Z(linearLayout, 300L, new iz7(mediaBarPermissionWidget, i22));
                        return linearLayout;
                    case 1:
                        k77[] k77VarArr2 = MediaBarPermissionWidget.Z;
                        CameraxCameraApiView cameraxCameraApiView = new CameraxCameraApiView(mediaBarPermissionWidget.getContext(), null, 14);
                        cameraxCameraApiView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        cameraxCameraApiView.e();
                        return cameraxCameraApiView;
                    case 2:
                        k77[] k77VarArr3 = MediaBarPermissionWidget.Z;
                        FrameLayout frameLayout = new FrameLayout(mediaBarPermissionWidget.getContext());
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a24.X(138 * dh4.c().getDisplayMetrics().density));
                        float f2 = 12;
                        layoutParams2.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density));
                        frameLayout.setLayoutParams(layoutParams2);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 12.0f);
                        frameLayout.setBackground(gradientDrawable);
                        frameLayout.setClipToOutline(true);
                        urd.B(new z9(gradientDrawable, continuation, i32), frameLayout);
                        e07.B(new ck5(((gz7) mediaBarPermissionWidget.b.getValue()).c, new jz7(mediaBarPermissionWidget, frameLayout, null), 5), mediaBarPermissionWidget.getViewLifecycleScope());
                        return frameLayout;
                    default:
                        k77[] k77VarArr4 = MediaBarPermissionWidget.Z;
                        LinearLayout linearLayout2 = new LinearLayout(mediaBarPermissionWidget.getContext());
                        linearLayout2.setOrientation(1);
                        linearLayout2.setVerticalGravity(16);
                        linearLayout2.setHorizontalGravity(1);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, a24.X(166 * dh4.c().getDisplayMetrics().density));
                        float f3 = 20;
                        float f4 = 0;
                        layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                        linearLayout2.setLayoutParams(layoutParams3);
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(linearLayout2.getContext(), null);
                        appCompatTextView2.setText(k2a.S);
                        nte.n.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setGravity(17);
                        AppCompatTextView appCompatTextView3 = new AppCompatTextView(linearLayout2.getContext(), null);
                        appCompatTextView3.setText(k2a.R);
                        nte.r.b(appCompatTextView3, yq4.b);
                        appCompatTextView3.setPadding(appCompatTextView3.getPaddingLeft(), a24.X(4 * dh4.c().getDisplayMetrics().density), appCompatTextView3.getPaddingRight(), a24.X(16 * dh4.c().getDisplayMetrics().density));
                        appCompatTextView3.setGravity(17);
                        OneMeButton oneMeButton = new OneMeButton(linearLayout2.getContext(), null);
                        oneMeButton.setText(k2a.L);
                        oneMeButton.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        a24.Z(oneMeButton, 300L, new iz7(mediaBarPermissionWidget, i6));
                        urd.B(new c3(appCompatTextView2, appCompatTextView3, continuation, i4), linearLayout2);
                        linearLayout2.addView(appCompatTextView2);
                        linearLayout2.addView(appCompatTextView3);
                        linearLayout2.addView(oneMeButton);
                        return linearLayout2;
                }
            }
        });
        final int i4 = 3;
        this.Y = binding(new s16(this) { // from class: hz7
            public final /* synthetic */ MediaBarPermissionWidget b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                int i22 = 0;
                int i32 = 20;
                int i42 = 17;
                int i5 = 16;
                Continuation continuation = null;
                int i6 = 1;
                MediaBarPermissionWidget mediaBarPermissionWidget = this.b;
                switch (i4) {
                    case 0:
                        k77[] k77VarArr = MediaBarPermissionWidget.Z;
                        LinearLayout linearLayout = new LinearLayout(mediaBarPermissionWidget.getContext());
                        linearLayout.setOrientation(1);
                        linearLayout.setVerticalGravity(16);
                        linearLayout.setHorizontalGravity(1);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                        float f = 4;
                        layoutParams.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(24 * dh4.c().getDisplayMetrics().density), a24.X(dh4.c().getDisplayMetrics().density * f), a24.X(f * dh4.c().getDisplayMetrics().density));
                        linearLayout.setLayoutParams(layoutParams);
                        Drawable drawableB = gq3.b(linearLayout.getContext(), i2a.e);
                        AppCompatImageView appCompatImageView = new AppCompatImageView(linearLayout.getContext(), null);
                        appCompatImageView.setImageDrawable(drawableB);
                        AppCompatTextView appCompatTextView = new AppCompatTextView(linearLayout.getContext(), null);
                        appCompatTextView.setText(k2a.M);
                        appCompatTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
                        appCompatTextView.setPadding(appCompatTextView.getPaddingLeft(), a24.X(10 * dh4.c().getDisplayMetrics().density), appCompatTextView.getPaddingRight(), appCompatTextView.getPaddingBottom());
                        nte.B.b(appCompatTextView, yq4.b);
                        urd.B(new c3(drawableB, appCompatTextView, continuation, i5), linearLayout);
                        linearLayout.addView(appCompatImageView);
                        linearLayout.addView(appCompatTextView);
                        a24.Z(linearLayout, 300L, new iz7(mediaBarPermissionWidget, i22));
                        return linearLayout;
                    case 1:
                        k77[] k77VarArr2 = MediaBarPermissionWidget.Z;
                        CameraxCameraApiView cameraxCameraApiView = new CameraxCameraApiView(mediaBarPermissionWidget.getContext(), null, 14);
                        cameraxCameraApiView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                        cameraxCameraApiView.e();
                        return cameraxCameraApiView;
                    case 2:
                        k77[] k77VarArr3 = MediaBarPermissionWidget.Z;
                        FrameLayout frameLayout = new FrameLayout(mediaBarPermissionWidget.getContext());
                        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, a24.X(138 * dh4.c().getDisplayMetrics().density));
                        float f2 = 12;
                        layoutParams2.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f2), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f2 * dh4.c().getDisplayMetrics().density), a24.X(8 * dh4.c().getDisplayMetrics().density));
                        frameLayout.setLayoutParams(layoutParams2);
                        GradientDrawable gradientDrawable = new GradientDrawable();
                        gradientDrawable.setCornerRadius(dh4.c().getDisplayMetrics().density * 12.0f);
                        frameLayout.setBackground(gradientDrawable);
                        frameLayout.setClipToOutline(true);
                        urd.B(new z9(gradientDrawable, continuation, i32), frameLayout);
                        e07.B(new ck5(((gz7) mediaBarPermissionWidget.b.getValue()).c, new jz7(mediaBarPermissionWidget, frameLayout, null), 5), mediaBarPermissionWidget.getViewLifecycleScope());
                        return frameLayout;
                    default:
                        k77[] k77VarArr4 = MediaBarPermissionWidget.Z;
                        LinearLayout linearLayout2 = new LinearLayout(mediaBarPermissionWidget.getContext());
                        linearLayout2.setOrientation(1);
                        linearLayout2.setVerticalGravity(16);
                        linearLayout2.setHorizontalGravity(1);
                        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, a24.X(166 * dh4.c().getDisplayMetrics().density));
                        float f3 = 20;
                        float f4 = 0;
                        layoutParams3.setMargins(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(dh4.c().getDisplayMetrics().density * f4), a24.X(f3 * dh4.c().getDisplayMetrics().density), a24.X(f4 * dh4.c().getDisplayMetrics().density));
                        linearLayout2.setLayoutParams(layoutParams3);
                        AppCompatTextView appCompatTextView2 = new AppCompatTextView(linearLayout2.getContext(), null);
                        appCompatTextView2.setText(k2a.S);
                        nte.n.b(appCompatTextView2, yq4.b);
                        appCompatTextView2.setGravity(17);
                        AppCompatTextView appCompatTextView3 = new AppCompatTextView(linearLayout2.getContext(), null);
                        appCompatTextView3.setText(k2a.R);
                        nte.r.b(appCompatTextView3, yq4.b);
                        appCompatTextView3.setPadding(appCompatTextView3.getPaddingLeft(), a24.X(4 * dh4.c().getDisplayMetrics().density), appCompatTextView3.getPaddingRight(), a24.X(16 * dh4.c().getDisplayMetrics().density));
                        appCompatTextView3.setGravity(17);
                        OneMeButton oneMeButton = new OneMeButton(linearLayout2.getContext(), null);
                        oneMeButton.setText(k2a.L);
                        oneMeButton.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                        a24.Z(oneMeButton, 300L, new iz7(mediaBarPermissionWidget, i6));
                        urd.B(new c3(appCompatTextView2, appCompatTextView3, continuation, i42), linearLayout2);
                        linearLayout2.addView(appCompatTextView2);
                        linearLayout2.addView(appCompatTextView3);
                        linearLayout2.addView(oneMeButton);
                        return linearLayout2;
                }
            }
        });
    }

    public final void l0() {
        t97 t97Var = this.a;
        if (((qna) t97Var.getValue()).b(qna.l)) {
            ((qna) t97Var.getValue()).f(new jrf(this, 1), qna.m, 157);
        } else {
            ((qna) t97Var.getValue()).f(new jrf(this, 1), qna.n, 162);
        }
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final void onActivityResumed(Activity activity) {
        ((gz7) this.b.getValue()).b.e();
        super.onActivityResumed(activity);
    }

    @Override // one.me.sdk.arch.Widget, defpackage.rr3
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        linearLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        k77[] k77VarArr = Z;
        k77 k77Var = k77VarArr[1];
        linearLayout.addView((FrameLayout) this.X.getValue());
        k77 k77Var2 = k77VarArr[2];
        linearLayout.addView((LinearLayout) this.Y.getValue());
        return linearLayout;
    }

    @Override // defpackage.rr3
    public final void onDestroyView(View view) {
        nl0 nl0Var = this.o;
        if (nl0Var.a()) {
            ((os1) nl0Var.getValue()).c();
        }
        super.onDestroyView(view);
    }

    @Override // defpackage.rr3
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        t97 t97Var = this.a;
        int i2 = 0;
        if (i != 157) {
            if (i != 162) {
                return;
            }
            int length = iArr.length;
            while (i2 < length) {
                if (iArr[i2] != -1) {
                    return;
                } else {
                    i2++;
                }
            }
            qna.l((qna) t97Var.getValue(), new jrf(this, 1), strArr, iArr, qna.n, k2a.O, k2a.N);
            return;
        }
        int length2 = iArr.length;
        while (i2 < length2) {
            if (iArr[i2] != -1) {
                return;
            } else {
                i2++;
            }
        }
        qna qnaVar = (qna) t97Var.getValue();
        jrf jrfVar = new jrf(this, 1);
        int i3 = k2a.Q;
        int i4 = k2a.P;
        qnaVar.getClass();
        qna.j(jrfVar, strArr, iArr, i3, i4);
    }

    public MediaBarPermissionWidget() {
        this(new Bundle(0));
    }
}
