package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Size;
import android.view.Display;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import java.text.NumberFormat;

/* loaded from: classes.dex */
public abstract class io9 {
    public boolean a = false;
    public Object b;
    public Object c;
    public Object d;

    public io9(FrameLayout frameLayout, f3b f3bVar) {
        this.c = frameLayout;
        this.d = f3bVar;
    }

    public void a(Bundle bundle) {
        if (this.a) {
            bundle.putCharSequence("android.summaryText", (CharSequence) this.d);
        }
        CharSequence charSequence = (CharSequence) this.c;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String strE = e();
        if (strE != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", strE);
        }
    }

    public abstract void b(b0d b0dVar);

    public RemoteViews c(int i) {
        boolean z;
        boolean z2;
        Resources resources = ((un9) this.b).a.getResources();
        RemoteViews remoteViews = new RemoteViews(((un9) this.b).a.getPackageName(), i);
        un9 un9Var = (un9) this.b;
        int i2 = un9Var.k;
        if (un9Var.i != null) {
            remoteViews.setViewVisibility(wpb.icon, 0);
            remoteViews.setImageViewBitmap(wpb.icon, d(((un9) this.b).i, 0, 0));
        }
        CharSequence charSequence = ((un9) this.b).e;
        if (charSequence != null) {
            remoteViews.setTextViewText(wpb.title, charSequence);
        }
        CharSequence charSequence2 = ((un9) this.b).f;
        boolean z3 = true;
        if (charSequence2 != null) {
            remoteViews.setTextViewText(wpb.text, charSequence2);
            z = true;
        } else {
            z = false;
        }
        ((un9) this.b).getClass();
        if (((un9) this.b).j > 0) {
            if (((un9) this.b).j > resources.getInteger(irb.status_bar_notification_info_maxnum)) {
                remoteViews.setTextViewText(wpb.info, resources.getString(rtb.status_bar_notification_info_overflow));
            } else {
                remoteViews.setTextViewText(wpb.info, NumberFormat.getIntegerInstance().format(((un9) this.b).j));
            }
            remoteViews.setViewVisibility(wpb.info, 0);
            z = true;
            z2 = true;
        } else {
            remoteViews.setViewVisibility(wpb.info, 8);
            z2 = false;
        }
        ((un9) this.b).getClass();
        un9 un9Var2 = (un9) this.b;
        if ((un9Var2.l ? un9Var2.F.when : 0L) == 0) {
            z3 = z2;
        } else if (un9Var2.m) {
            remoteViews.setViewVisibility(wpb.chronometer, 0);
            int i3 = wpb.chronometer;
            un9 un9Var3 = (un9) this.b;
            remoteViews.setLong(i3, "setBase", (SystemClock.elapsedRealtime() - System.currentTimeMillis()) + (un9Var3.l ? un9Var3.F.when : 0L));
            remoteViews.setBoolean(wpb.chronometer, "setStarted", true);
            ((un9) this.b).getClass();
        } else {
            remoteViews.setViewVisibility(wpb.time, 0);
            int i4 = wpb.time;
            un9 un9Var4 = (un9) this.b;
            remoteViews.setLong(i4, "setTime", un9Var4.l ? un9Var4.F.when : 0L);
        }
        remoteViews.setViewVisibility(wpb.right_side, z3 ? 0 : 8);
        remoteViews.setViewVisibility(wpb.line3, z ? 0 : 8);
        return remoteViews;
    }

    public Bitmap d(IconCompat iconCompat, int i, int i2) throws PackageManager.NameNotFoundException {
        Object obj;
        ApplicationInfo applicationInfo;
        Resources resourcesForApplication;
        Context context = ((un9) this.b).a;
        if (iconCompat.a == 2 && (obj = iconCompat.b) != null) {
            String str = (String) obj;
            if (str.contains(":")) {
                String str2 = str.split(":", -1)[1];
                String str3 = str2.split("/", -1)[0];
                String str4 = str2.split("/", -1)[1];
                String str5 = str.split(":", -1)[0];
                if (!"0_resource_name_obfuscated".equals(str4)) {
                    String strF = iconCompat.f();
                    if ("android".equals(strF)) {
                        resourcesForApplication = Resources.getSystem();
                    } else {
                        PackageManager packageManager = context.getPackageManager();
                        try {
                            applicationInfo = packageManager.getApplicationInfo(strF, 8192);
                        } catch (PackageManager.NameNotFoundException unused) {
                        }
                        resourcesForApplication = applicationInfo != null ? packageManager.getResourcesForApplication(applicationInfo) : null;
                    }
                    int identifier = resourcesForApplication.getIdentifier(str4, str3, str5);
                    if (iconCompat.e != identifier) {
                        iconCompat.e = identifier;
                    }
                }
            }
        }
        Drawable drawableC = zn6.c(zn6.d(iconCompat, context), context);
        int intrinsicWidth = i2 == 0 ? drawableC.getIntrinsicWidth() : i2;
        if (i2 == 0) {
            i2 = drawableC.getIntrinsicHeight();
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, i2, Bitmap.Config.ARGB_8888);
        drawableC.setBounds(0, 0, intrinsicWidth, i2);
        if (i != 0) {
            drawableC.mutate().setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        drawableC.draw(new Canvas(bitmapCreateBitmap));
        return bitmapCreateBitmap;
    }

    public String e() {
        return null;
    }

    public abstract View f();

    public abstract Bitmap g();

    public RemoteViews h() {
        return null;
    }

    public RemoteViews i() {
        return null;
    }

    public abstract void j();

    public abstract void k();

    public abstract void l(y4e y4eVar, xz xzVar);

    public void m() {
        View viewF = f();
        if (viewF == null || !this.a) {
            return;
        }
        FrameLayout frameLayout = (FrameLayout) this.c;
        Size size = new Size(frameLayout.getWidth(), frameLayout.getHeight());
        int layoutDirection = frameLayout.getLayoutDirection();
        f3b f3bVar = (f3b) this.d;
        f3bVar.getClass();
        if (size.getHeight() == 0 || size.getWidth() == 0) {
            size.toString();
            return;
        }
        if (f3bVar.f()) {
            if (viewF instanceof TextureView) {
                ((TextureView) viewF).setTransform(f3bVar.d());
            } else {
                Display display = viewF.getDisplay();
                if (!f3bVar.g || display == null || display.getRotation() != f3bVar.e) {
                }
                boolean z = f3bVar.g;
                if (!z) {
                    if ((!z ? f3bVar.c : -z3d.O(f3bVar.e)) != 0) {
                    }
                }
            }
            RectF rectFE = f3bVar.e(size, layoutDirection);
            viewF.setPivotX(0.0f);
            viewF.setPivotY(0.0f);
            viewF.setScaleX(rectFE.width() / f3bVar.a.getWidth());
            viewF.setScaleY(rectFE.height() / f3bVar.a.getHeight());
            viewF.setTranslationX(rectFE.left - viewF.getLeft());
            viewF.setTranslationY(rectFE.top - viewF.getTop());
        }
    }

    public void n(un9 un9Var) {
        if (((un9) this.b) != un9Var) {
            this.b = un9Var;
            if (un9Var != null) {
                un9Var.q(this);
            }
        }
    }

    public abstract ch7 o();

    public io9() {
    }
}
