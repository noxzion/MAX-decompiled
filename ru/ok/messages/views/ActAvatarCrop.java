package ru.ok.messages.views;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import defpackage.a06;
import defpackage.eja;
import defpackage.gc0;
import defpackage.jlc;
import defpackage.jmb;
import defpackage.k93;
import defpackage.km4;
import defpackage.mnc;
import defpackage.o2a;
import defpackage.o5;
import defpackage.r5;
import defpackage.s0a;
import defpackage.s59;
import defpackage.u0a;
import defpackage.v0a;
import defpackage.xg9;
import defpackage.xub;
import defpackage.yqb;
import defpackage.ywa;
import defpackage.z66;
import defpackage.zrb;
import one.me.sdk.uikit.common.button.OneMeButton;
import ru.ok.messages.views.ActAvatarCrop;
import ru.ok.messages.views.widgets.AvatarCropView;

/* loaded from: classes2.dex */
public class ActAvatarCrop extends r5 implements gc0 {
    public static final /* synthetic */ int h1 = 0;
    public AvatarCropView Y0;
    public ImageView Z0;
    public ImageView a1;
    public ImageView b1;
    public OneMeButton c1;
    public ImageView d1;
    public Point e1;
    public final Matrix f1 = new Matrix();
    public boolean g1 = false;

    @Override // defpackage.r5
    public final String Z() {
        return "AVATAR_CROP";
    }

    @Override // defpackage.r5
    public final void d0() {
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) {
        final int i = 1;
        final int i2 = 0;
        super.onCreate(bundle);
        Window window = getWindow();
        s59 s59Var = km4.y0;
        if (window != null) {
            window.getDecorView().setSystemUiVisibility(1280);
            window.clearFlags(67108864);
            window.setStatusBarColor(getColor(jmb.transparent));
            window.setNavigationBarColor(s59Var.n(this).g().b().a.i);
        }
        setContentView(zrb.act_avatar_crop);
        Uri uri = (Uri) getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI");
        findViewById(yqb.bottom_background).setBackgroundColor(s59Var.n(this).g().b().a.i);
        s59Var.n(this).g();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-1);
        ImageView imageView = (ImageView) findViewById(yqb.rotate);
        this.Z0 = imageView;
        imageView.setImageTintList(colorStateListValueOf);
        this.Z0.setOnClickListener(new View.OnClickListener(this) { // from class: l5
            public final /* synthetic */ ActAvatarCrop b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i3 = 1;
                final ActAvatarCrop actAvatarCrop = this.b;
                final int i4 = 0;
                switch (i2) {
                    case 0:
                        kw3 kw3Var = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var.d) {
                            float f = kw3Var.p;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(90.0f);
                            valueAnimatorOfFloat.setDuration(250L);
                            valueAnimatorOfFloat.addUpdateListener(new gfc(kw3Var, f, 2));
                            valueAnimatorOfFloat.addListener(kw3Var);
                            valueAnimatorOfFloat.start();
                            actAvatarCrop.g1 = !actAvatarCrop.g1;
                            Matrix matrix = actAvatarCrop.f1;
                            Point point = actAvatarCrop.e1;
                            matrix.postRotate(90.0f, point.x / 2.0f, point.y / 2.0f);
                            break;
                        }
                        break;
                    case 1:
                        kw3 kw3Var2 = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var2.d) {
                            float fV = e07.v(kw3Var2.k, 0);
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fV, -fV);
                            valueAnimatorOfFloat2.setDuration(250L);
                            valueAnimatorOfFloat2.addUpdateListener(new c00(6, kw3Var2));
                            valueAnimatorOfFloat2.addListener(kw3Var2);
                            valueAnimatorOfFloat2.start();
                            Matrix matrix2 = actAvatarCrop.f1;
                            Point point2 = actAvatarCrop.e1;
                            matrix2.postScale(-1.0f, 1.0f, point2.x / 2.0f, point2.y / 2.0f);
                            break;
                        }
                        break;
                    case 2:
                        int i5 = ActAvatarCrop.h1;
                        actAvatarCrop.finish();
                        break;
                    case 3:
                        actAvatarCrop.g1 = false;
                        AvatarCropView avatarCropView = actAvatarCrop.Y0;
                        kw3 kw3Var3 = (kw3) avatarCropView.getZoomableController();
                        kw3Var3.reset();
                        kw3Var3.e();
                        if (avatarCropView.S0 > 0 && avatarCropView.T0 == 0) {
                            ((kw3) avatarCropView.getZoomableController()).d(avatarCropView.S0);
                        }
                        avatarCropView.f(kw3Var3.k);
                        actAvatarCrop.f1.reset();
                        actAvatarCrop.c1.setVisibility(8);
                        break;
                    default:
                        int i6 = ActAvatarCrop.h1;
                        ((o2a) ((k93) actAvatarCrop.O0.b)).getClass();
                        nqc nqcVar = nqc.a;
                        mv9 mv9Var = new mv9(2, new m5(0, actAvatarCrop));
                        mbe mbeVarT = nqcVar.t();
                        mbeVarT.getClass();
                        mv9Var.m(((nbe) mbeVarT).a()).i(((nbe) nqcVar.t()).b()).k(new pn1(new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i4) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }, 2, new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i3) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }));
                        break;
                }
            }
        });
        ImageView imageView2 = (ImageView) findViewById(yqb.flip_horizontally);
        this.a1 = imageView2;
        imageView2.setImageTintList(colorStateListValueOf);
        this.a1.setOnClickListener(new View.OnClickListener(this) { // from class: l5
            public final /* synthetic */ ActAvatarCrop b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i3 = 1;
                final ActAvatarCrop actAvatarCrop = this.b;
                final int i4 = 0;
                switch (i) {
                    case 0:
                        kw3 kw3Var = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var.d) {
                            float f = kw3Var.p;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(90.0f);
                            valueAnimatorOfFloat.setDuration(250L);
                            valueAnimatorOfFloat.addUpdateListener(new gfc(kw3Var, f, 2));
                            valueAnimatorOfFloat.addListener(kw3Var);
                            valueAnimatorOfFloat.start();
                            actAvatarCrop.g1 = !actAvatarCrop.g1;
                            Matrix matrix = actAvatarCrop.f1;
                            Point point = actAvatarCrop.e1;
                            matrix.postRotate(90.0f, point.x / 2.0f, point.y / 2.0f);
                            break;
                        }
                        break;
                    case 1:
                        kw3 kw3Var2 = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var2.d) {
                            float fV = e07.v(kw3Var2.k, 0);
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fV, -fV);
                            valueAnimatorOfFloat2.setDuration(250L);
                            valueAnimatorOfFloat2.addUpdateListener(new c00(6, kw3Var2));
                            valueAnimatorOfFloat2.addListener(kw3Var2);
                            valueAnimatorOfFloat2.start();
                            Matrix matrix2 = actAvatarCrop.f1;
                            Point point2 = actAvatarCrop.e1;
                            matrix2.postScale(-1.0f, 1.0f, point2.x / 2.0f, point2.y / 2.0f);
                            break;
                        }
                        break;
                    case 2:
                        int i5 = ActAvatarCrop.h1;
                        actAvatarCrop.finish();
                        break;
                    case 3:
                        actAvatarCrop.g1 = false;
                        AvatarCropView avatarCropView = actAvatarCrop.Y0;
                        kw3 kw3Var3 = (kw3) avatarCropView.getZoomableController();
                        kw3Var3.reset();
                        kw3Var3.e();
                        if (avatarCropView.S0 > 0 && avatarCropView.T0 == 0) {
                            ((kw3) avatarCropView.getZoomableController()).d(avatarCropView.S0);
                        }
                        avatarCropView.f(kw3Var3.k);
                        actAvatarCrop.f1.reset();
                        actAvatarCrop.c1.setVisibility(8);
                        break;
                    default:
                        int i6 = ActAvatarCrop.h1;
                        ((o2a) ((k93) actAvatarCrop.O0.b)).getClass();
                        nqc nqcVar = nqc.a;
                        mv9 mv9Var = new mv9(2, new m5(0, actAvatarCrop));
                        mbe mbeVarT = nqcVar.t();
                        mbeVarT.getClass();
                        mv9Var.m(((nbe) mbeVarT).a()).i(((nbe) nqcVar.t()).b()).k(new pn1(new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i4) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }, 2, new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i3) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }));
                        break;
                }
            }
        });
        ImageView imageView3 = (ImageView) findViewById(yqb.close);
        this.b1 = imageView3;
        imageView3.setImageTintList(colorStateListValueOf);
        final int i3 = 2;
        this.b1.setOnClickListener(new View.OnClickListener(this) { // from class: l5
            public final /* synthetic */ ActAvatarCrop b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i32 = 1;
                final ActAvatarCrop actAvatarCrop = this.b;
                final int i4 = 0;
                switch (i3) {
                    case 0:
                        kw3 kw3Var = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var.d) {
                            float f = kw3Var.p;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(90.0f);
                            valueAnimatorOfFloat.setDuration(250L);
                            valueAnimatorOfFloat.addUpdateListener(new gfc(kw3Var, f, 2));
                            valueAnimatorOfFloat.addListener(kw3Var);
                            valueAnimatorOfFloat.start();
                            actAvatarCrop.g1 = !actAvatarCrop.g1;
                            Matrix matrix = actAvatarCrop.f1;
                            Point point = actAvatarCrop.e1;
                            matrix.postRotate(90.0f, point.x / 2.0f, point.y / 2.0f);
                            break;
                        }
                        break;
                    case 1:
                        kw3 kw3Var2 = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var2.d) {
                            float fV = e07.v(kw3Var2.k, 0);
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fV, -fV);
                            valueAnimatorOfFloat2.setDuration(250L);
                            valueAnimatorOfFloat2.addUpdateListener(new c00(6, kw3Var2));
                            valueAnimatorOfFloat2.addListener(kw3Var2);
                            valueAnimatorOfFloat2.start();
                            Matrix matrix2 = actAvatarCrop.f1;
                            Point point2 = actAvatarCrop.e1;
                            matrix2.postScale(-1.0f, 1.0f, point2.x / 2.0f, point2.y / 2.0f);
                            break;
                        }
                        break;
                    case 2:
                        int i5 = ActAvatarCrop.h1;
                        actAvatarCrop.finish();
                        break;
                    case 3:
                        actAvatarCrop.g1 = false;
                        AvatarCropView avatarCropView = actAvatarCrop.Y0;
                        kw3 kw3Var3 = (kw3) avatarCropView.getZoomableController();
                        kw3Var3.reset();
                        kw3Var3.e();
                        if (avatarCropView.S0 > 0 && avatarCropView.T0 == 0) {
                            ((kw3) avatarCropView.getZoomableController()).d(avatarCropView.S0);
                        }
                        avatarCropView.f(kw3Var3.k);
                        actAvatarCrop.f1.reset();
                        actAvatarCrop.c1.setVisibility(8);
                        break;
                    default:
                        int i6 = ActAvatarCrop.h1;
                        ((o2a) ((k93) actAvatarCrop.O0.b)).getClass();
                        nqc nqcVar = nqc.a;
                        mv9 mv9Var = new mv9(2, new m5(0, actAvatarCrop));
                        mbe mbeVarT = nqcVar.t();
                        mbeVarT.getClass();
                        mv9Var.m(((nbe) mbeVarT).a()).i(((nbe) nqcVar.t()).b()).k(new pn1(new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i4) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }, 2, new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i32) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }));
                        break;
                }
            }
        });
        OneMeButton oneMeButton = (OneMeButton) findViewById(yqb.reset);
        this.c1 = oneMeButton;
        oneMeButton.setText(xub.f134oneme_avatar_rop_reset);
        this.c1.setSize(v0a.a);
        this.c1.setMode(u0a.o);
        this.c1.setAppearance(s0a.X);
        final int i4 = 3;
        this.c1.setOnClickListener(new View.OnClickListener(this) { // from class: l5
            public final /* synthetic */ ActAvatarCrop b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i32 = 1;
                final ActAvatarCrop actAvatarCrop = this.b;
                final int i42 = 0;
                switch (i4) {
                    case 0:
                        kw3 kw3Var = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var.d) {
                            float f = kw3Var.p;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(90.0f);
                            valueAnimatorOfFloat.setDuration(250L);
                            valueAnimatorOfFloat.addUpdateListener(new gfc(kw3Var, f, 2));
                            valueAnimatorOfFloat.addListener(kw3Var);
                            valueAnimatorOfFloat.start();
                            actAvatarCrop.g1 = !actAvatarCrop.g1;
                            Matrix matrix = actAvatarCrop.f1;
                            Point point = actAvatarCrop.e1;
                            matrix.postRotate(90.0f, point.x / 2.0f, point.y / 2.0f);
                            break;
                        }
                        break;
                    case 1:
                        kw3 kw3Var2 = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var2.d) {
                            float fV = e07.v(kw3Var2.k, 0);
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fV, -fV);
                            valueAnimatorOfFloat2.setDuration(250L);
                            valueAnimatorOfFloat2.addUpdateListener(new c00(6, kw3Var2));
                            valueAnimatorOfFloat2.addListener(kw3Var2);
                            valueAnimatorOfFloat2.start();
                            Matrix matrix2 = actAvatarCrop.f1;
                            Point point2 = actAvatarCrop.e1;
                            matrix2.postScale(-1.0f, 1.0f, point2.x / 2.0f, point2.y / 2.0f);
                            break;
                        }
                        break;
                    case 2:
                        int i5 = ActAvatarCrop.h1;
                        actAvatarCrop.finish();
                        break;
                    case 3:
                        actAvatarCrop.g1 = false;
                        AvatarCropView avatarCropView = actAvatarCrop.Y0;
                        kw3 kw3Var3 = (kw3) avatarCropView.getZoomableController();
                        kw3Var3.reset();
                        kw3Var3.e();
                        if (avatarCropView.S0 > 0 && avatarCropView.T0 == 0) {
                            ((kw3) avatarCropView.getZoomableController()).d(avatarCropView.S0);
                        }
                        avatarCropView.f(kw3Var3.k);
                        actAvatarCrop.f1.reset();
                        actAvatarCrop.c1.setVisibility(8);
                        break;
                    default:
                        int i6 = ActAvatarCrop.h1;
                        ((o2a) ((k93) actAvatarCrop.O0.b)).getClass();
                        nqc nqcVar = nqc.a;
                        mv9 mv9Var = new mv9(2, new m5(0, actAvatarCrop));
                        mbe mbeVarT = nqcVar.t();
                        mbeVarT.getClass();
                        mv9Var.m(((nbe) mbeVarT).a()).i(((nbe) nqcVar.t()).b()).k(new pn1(new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i42) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }, 2, new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i32) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }));
                        break;
                }
            }
        });
        ImageView imageView4 = (ImageView) findViewById(yqb.done);
        this.d1 = imageView4;
        imageView4.setImageTintList(colorStateListValueOf);
        final int i5 = 4;
        this.d1.setOnClickListener(new View.OnClickListener(this) { // from class: l5
            public final /* synthetic */ ActAvatarCrop b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                final int i32 = 1;
                final ActAvatarCrop actAvatarCrop = this.b;
                final int i42 = 0;
                switch (i5) {
                    case 0:
                        kw3 kw3Var = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var.d) {
                            float f = kw3Var.p;
                            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(90.0f);
                            valueAnimatorOfFloat.setDuration(250L);
                            valueAnimatorOfFloat.addUpdateListener(new gfc(kw3Var, f, 2));
                            valueAnimatorOfFloat.addListener(kw3Var);
                            valueAnimatorOfFloat.start();
                            actAvatarCrop.g1 = !actAvatarCrop.g1;
                            Matrix matrix = actAvatarCrop.f1;
                            Point point = actAvatarCrop.e1;
                            matrix.postRotate(90.0f, point.x / 2.0f, point.y / 2.0f);
                            break;
                        }
                        break;
                    case 1:
                        kw3 kw3Var2 = (kw3) actAvatarCrop.Y0.getZoomableController();
                        if (!kw3Var2.d) {
                            float fV = e07.v(kw3Var2.k, 0);
                            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fV, -fV);
                            valueAnimatorOfFloat2.setDuration(250L);
                            valueAnimatorOfFloat2.addUpdateListener(new c00(6, kw3Var2));
                            valueAnimatorOfFloat2.addListener(kw3Var2);
                            valueAnimatorOfFloat2.start();
                            Matrix matrix2 = actAvatarCrop.f1;
                            Point point2 = actAvatarCrop.e1;
                            matrix2.postScale(-1.0f, 1.0f, point2.x / 2.0f, point2.y / 2.0f);
                            break;
                        }
                        break;
                    case 2:
                        int i52 = ActAvatarCrop.h1;
                        actAvatarCrop.finish();
                        break;
                    case 3:
                        actAvatarCrop.g1 = false;
                        AvatarCropView avatarCropView = actAvatarCrop.Y0;
                        kw3 kw3Var3 = (kw3) avatarCropView.getZoomableController();
                        kw3Var3.reset();
                        kw3Var3.e();
                        if (avatarCropView.S0 > 0 && avatarCropView.T0 == 0) {
                            ((kw3) avatarCropView.getZoomableController()).d(avatarCropView.S0);
                        }
                        avatarCropView.f(kw3Var3.k);
                        actAvatarCrop.f1.reset();
                        actAvatarCrop.c1.setVisibility(8);
                        break;
                    default:
                        int i6 = ActAvatarCrop.h1;
                        ((o2a) ((k93) actAvatarCrop.O0.b)).getClass();
                        nqc nqcVar = nqc.a;
                        mv9 mv9Var = new mv9(2, new m5(0, actAvatarCrop));
                        mbe mbeVarT = nqcVar.t();
                        mbeVarT.getClass();
                        mv9Var.m(((nbe) mbeVarT).a()).i(((nbe) nqcVar.t()).b()).k(new pn1(new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i42) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }, 2, new of3() { // from class: n5
                            @Override // defpackage.of3
                            public final void accept(Object obj) {
                                ActAvatarCrop actAvatarCrop2 = actAvatarCrop;
                                switch (i32) {
                                    case 0:
                                        Rect rect = (Rect) obj;
                                        int i7 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        Intent intent = new Intent();
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_ABSOLUTE", rect);
                                        Point point3 = actAvatarCrop2.e1;
                                        float f2 = rect.left;
                                        float f3 = point3.x;
                                        float f4 = rect.top;
                                        float f5 = point3.y;
                                        intent.putExtra("ru.ok.tamtam.extra.CROPPED_RECT", new RectF(f2 / f3, f4 / f5, rect.right / f3, rect.bottom / f5));
                                        intent.putExtra("ru.ok.tamtam.extra.URI", (Uri) actAvatarCrop2.getIntent().getParcelableExtra("ru.ok.tamtam.extra.URI"));
                                        intent.putExtra("ru.ok.tamtam.extra.FILE_PATH", actAvatarCrop2.getIntent().getStringExtra("ru.ok.tamtam.extra.FILE_PATH"));
                                        actAvatarCrop2.setResult(-1, intent);
                                        actAvatarCrop2.finish();
                                        if (actAvatarCrop2.getIntent().getBooleanExtra("ru.ok.tamtam.extra.NO_ANIM ", false)) {
                                            actAvatarCrop2.overridePendingTransition(0, 0);
                                            break;
                                        }
                                        break;
                                    default:
                                        int i8 = ActAvatarCrop.h1;
                                        actAvatarCrop2.getClass();
                                        udd.n("ru.ok.messages.views.ActAvatarCrop", "Error occurred during applying image transformation. Error: " + ((Throwable) obj).toString());
                                        actAvatarCrop2.setResult(0);
                                        int i9 = cic.D;
                                        Handler handler = a06.h;
                                        a06.H(1, actAvatarCrop2, actAvatarCrop2.getString(i9));
                                        actAvatarCrop2.finish();
                                        break;
                                }
                            }
                        }));
                        break;
                }
            }
        });
        this.Y0 = (AvatarCropView) findViewById(yqb.crop);
        if (getIntent().getBooleanExtra("ru.ok.tamtam.extra.FOR_CHAT_BACKGROUND", false)) {
            this.Y0.setMode(1);
            setRequestedOrientation(1);
        } else {
            this.Y0.setMode(0);
        }
        this.Y0.setZoomEnabled(true);
        AvatarCropView avatarCropView = this.Y0;
        z66 z66Var = new z66(getResources());
        z66Var.l = jlc.j;
        z66Var.b = 0;
        avatarCropView.setHierarchy(z66Var.a());
        ywa ywaVar = a06.a.get();
        ywaVar.c(uri);
        ywaVar.h = new o5(i2, this);
        this.Y0.setController(ywaVar.a());
        this.Y0.setTransformChangeListener(this);
    }

    @Override // defpackage.r5, androidx.fragment.app.b, android.app.Activity
    public final void onResume() {
        super.onResume();
        xg9 xg9VarM = ((o2a) ((k93) this.O0.b)).m();
        mnc mncVar = mnc.AVATAR_PICKER_CROP;
        eja ejaVar = eja.e;
        xg9VarM.f(mncVar, eja.e);
    }
}
