package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.renderscript.RenderScript;
import android.text.TextUtils;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import one.me.sdk.richvector.VectorPath;
import one.me.sdk.uikit.common.button.OneMeButton;
import one.me.sdk.uikit.common.views.OneMeDraweeView;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class cc3 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ cc3(cv4 cv4Var, Context context) {
        this.a = 2;
        this.b = context;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        Object next;
        Object next2;
        int i = 3;
        int i2 = 1;
        Display defaultDisplay = null;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((InputMethodManager) this.b.getSystemService("input_method")).isActive());
            case 1:
                return xy6.n(this.b);
            case 2:
                Context context = this.b;
                Bitmap bitmapA = xy6.A(context, 0);
                int width = bitmapA != null ? bitmapA.getWidth() : 0;
                int i3 = context.getResources().getDisplayMetrics().densityDpi;
                int iIntValue = 48;
                Map mapT = ju7.T(new wia(240, 48), new wia(320, 64), new wia(480, 96), new wia(640, 96));
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : mapT.entrySet()) {
                    if (((Number) entry.getKey()).intValue() <= i3) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                if (it.hasNext()) {
                    next = it.next();
                    if (it.hasNext()) {
                        int iIntValue2 = ((Number) ((Map.Entry) next).getKey()).intValue();
                        do {
                            Object next3 = it.next();
                            int iIntValue3 = ((Number) ((Map.Entry) next3).getKey()).intValue();
                            if (iIntValue2 < iIntValue3) {
                                next = next3;
                                iIntValue2 = iIntValue3;
                            }
                        } while (it.hasNext());
                    }
                } else {
                    next = null;
                }
                Map.Entry entry2 = (Map.Entry) next;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry3 : mapT.entrySet()) {
                    if (((Number) entry3.getKey()).intValue() > i3) {
                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                    }
                }
                Iterator it2 = linkedHashMap2.entrySet().iterator();
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (it2.hasNext()) {
                        int iIntValue4 = ((Number) ((Map.Entry) next2).getKey()).intValue();
                        do {
                            Object next4 = it2.next();
                            int iIntValue5 = ((Number) ((Map.Entry) next4).getKey()).intValue();
                            if (iIntValue4 > iIntValue5) {
                                next2 = next4;
                                iIntValue4 = iIntValue5;
                            }
                        } while (it2.hasNext());
                    }
                } else {
                    next2 = null;
                }
                Map.Entry entry4 = (Map.Entry) next2;
                String name = context.getClass().getName();
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, name, "phoneDensity: " + i3 + "; lowerDensity: " + entry2 + "; higherDensity: " + entry4, null);
                }
                if (entry4 != null && ((Number) entry4.getKey()).intValue() == i3) {
                    iIntValue = ((Number) entry4.getValue()).intValue();
                } else if ((entry2 != null ? (Integer) entry2.getKey() : null) != null && ((Number) entry2.getKey()).intValue() >= i3) {
                    iIntValue = ((Number) entry2.getValue()).intValue();
                } else if (entry4 != null) {
                    iIntValue = ((Number) entry4.getValue()).intValue();
                }
                String name2 = cv4.class.getName();
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, name2, me4.g("Emoji size by density: ", iIntValue, context.getResources().getDisplayMetrics().densityDpi, ", density:"), null);
                }
                float f = width / 13;
                String name3 = cv4.class.getName();
                fn6 fn6Var3 = udd.e;
                if (fn6Var3 != null && fn6Var3.c()) {
                    fn6Var3.d(tn7.X, name3, "Calculated emoji size in sprite before coarce: " + f, null);
                }
                float f2 = iIntValue;
                if (f > f2) {
                    f = f2;
                }
                if (f <= 0.0f) {
                    String name4 = cv4.class.getName();
                    fn6 fn6Var4 = udd.e;
                    if (fn6Var4 != null && fn6Var4.c()) {
                        fn6Var4.d(tn7.X, name4, wn6.h(width, "Fallback for emoji size. Sprite width: "), null);
                    }
                    f = 48.0f;
                }
                String name5 = cv4.class.getName();
                fn6 fn6Var5 = udd.e;
                if (fn6Var5 != null && fn6Var5.c()) {
                    fn6Var5.d(tn7.X, name5, "Sprite width: " + width + "; Calculated emoji size in sprite: " + f, null);
                }
                return Float.valueOf(f);
            case 3:
                br7 br7Var = new br7(this.b, null);
                br7Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1, 17));
                br7Var.setVisibility(8);
                return br7Var;
            case 4:
                int i4 = EndlessRecyclerView2.m2;
                int i5 = Build.VERSION.SDK_INT;
                Context context2 = this.b;
                if (i5 >= 30) {
                    defaultDisplay = context2.getDisplay();
                } else {
                    WindowManager windowManager = (WindowManager) hq3.b(context2, WindowManager.class);
                    if (windowManager != null) {
                        defaultDisplay = windowManager.getDefaultDisplay();
                    }
                }
                return Long.valueOf((defaultDisplay != null ? defaultDisplay.getRefreshRate() : 0.0f) > 0.0f ? a24.Y(1000000000 / r12) : 160000000L);
            case 5:
                ex exVar = new ex(this.b, 3);
                return new f54((Context) exVar.o, (HashMap) exVar.X, exVar.c, (y7e) exVar.Y, exVar.b);
            case 6:
                return new f64(this.b);
            case 7:
                return new qo0(this.b);
            case 8:
                AppCompatTextView appCompatTextView = new AppCompatTextView(this.b, null);
                nte.o.b(appCompatTextView, yq4.b);
                appCompatTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                float f3 = 12;
                appCompatTextView.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f3), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f3 * dh4.c().getDisplayMetrics().density), appCompatTextView.getPaddingBottom());
                appCompatTextView.setTextColor(km4.y0.r(appCompatTextView).getText().b);
                return appCompatTextView;
            case 9:
                sxa sxaVar = new sxa(this.b);
                sxaVar.a(phc.u0);
                return sxaVar;
            case 10:
                return RenderScript.create(this.b);
            case 11:
                dw9 dw9Var = new dw9(this.b);
                nte.D.b(dw9Var, yq4.b);
                dw9Var.setMaxLines(1);
                dw9Var.setEllipsize(TextUtils.TruncateAt.END);
                float f4 = 12;
                dw9Var.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f4), dw9Var.getPaddingTop(), a24.X(f4 * dh4.c().getDisplayMetrics().density), dw9Var.getPaddingBottom());
                dw9Var.setTextColor(-855638017);
                fja.d(dw9Var);
                return dw9Var;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                View view = new View(this.b);
                view.setBackgroundColor(268435455);
                return view;
            case 13:
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(this.b, null);
                appCompatTextView2.setTextColor(km4.y0.r(appCompatTextView2).getText().b);
                nte.o.b(appCompatTextView2, yq4.b);
                appCompatTextView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
                float f5 = 12;
                appCompatTextView2.setPaddingRelative(a24.X(dh4.c().getDisplayMetrics().density * f5), a24.X(4 * dh4.c().getDisplayMetrics().density), a24.X(f5 * dh4.c().getDisplayMetrics().density), appCompatTextView2.getPaddingBottom());
                return appCompatTextView2;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                sxa sxaVar2 = new sxa(this.b);
                sxaVar2.a(phc.u0);
                return sxaVar2;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                jqd jqdVar = new jqd(this.b);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 80;
                jqdVar.setLayoutParams(layoutParams);
                return jqdVar;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ImageView imageView = new ImageView(this.b);
                imageView.setId(qhc.V);
                float f6 = 36;
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f6), a24.X(f6 * dh4.c().getDisplayMetrics().density));
                layoutParams2.gravity = 80;
                layoutParams2.setMargins(a24.X(12 * dh4.c().getDisplayMetrics().density), ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin, ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
                imageView.setLayoutParams(layoutParams2);
                me4.o(4, dh4.c().getDisplayMetrics().density, imageView);
                imageView.setImageResource(phc.a1);
                urd.B(new ac2(i, 0 == true ? 1 : 0, i2), imageView);
                return imageView;
            case LangUtils.HASH_SEED /* 17 */:
                return new mz9(this.b);
            case 18:
                OneMeDraweeView oneMeDraweeView = new OneMeDraweeView(this.b);
                oneMeDraweeView.setOutlineProvider(new eu3(dh4.c().getDisplayMetrics().density * 4.0f));
                r75 r75Var = ((y66) oneMeDraweeView.getHierarchy()).e;
                r75Var.A0 = 0;
                if (r75Var.z0 == 1) {
                    r75Var.z0 = 0;
                }
                return oneMeDraweeView;
            case 19:
                int i6 = snb.ic_add_button_28;
                Context context3 = this.b;
                EnhancedVectorDrawable enhancedVectorDrawable = new EnhancedVectorDrawable(context3, i6);
                s59 s59Var = km4.y0;
                xs7.P(enhancedVectorDrawable, "background", s59Var.n(context3).g().b().a.f);
                xs7.P(enhancedVectorDrawable, "plus", s59Var.n(context3).g().getIcon().b);
                return enhancedVectorDrawable;
            case 20:
                int i7 = mnb.ic_online_24;
                Context context4 = this.b;
                EnhancedVectorDrawable enhancedVectorDrawable2 = new EnhancedVectorDrawable(context4, i7);
                s59 s59Var2 = km4.y0;
                xs7.P(enhancedVectorDrawable2, "online", rf0.d(s59Var2, context4).e);
                nd0 nd0VarB = s59Var2.n(context4).g().b();
                VectorPath vectorPathFindPath = enhancedVectorDrawable2.findPath("online");
                if (vectorPathFindPath != null) {
                    vectorPathFindPath.setStrokeColor(nd0VarB.i);
                    enhancedVectorDrawable2.invalidatePath();
                }
                return enhancedVectorDrawable2;
            case 21:
                int i8 = mnb.ic_delete_filled_apart_24;
                Context context5 = this.b;
                EnhancedVectorDrawable enhancedVectorDrawable3 = new EnhancedVectorDrawable(context5, i8);
                s59 s59Var3 = km4.y0;
                s59Var3.n(context5).g();
                xs7.P(enhancedVectorDrawable3, "cross", -1);
                xs7.P(enhancedVectorDrawable3, "circle_background", rf0.d(s59Var3, context5).i);
                return enhancedVectorDrawable3;
            case 22:
                k77[] k77VarArr = OneMeButton.F0;
                return new AppCompatImageView(this.b, null);
            case 23:
                k77[] k77VarArr2 = OneMeButton.F0;
                return new AppCompatImageView(this.b, null);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                k77[] k77VarArr3 = OneMeButton.F0;
                return new TextView(this.b);
            case 25:
                ImageView imageView2 = new ImageView(this.b);
                float f7 = 24;
                imageView2.setLayoutParams(new LinearLayout.LayoutParams(a24.X(dh4.c().getDisplayMetrics().density * f7), a24.X(f7 * dh4.c().getDisplayMetrics().density)));
                imageView2.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                return imageView2;
            case 26:
                AppCompatTextView appCompatTextView3 = new AppCompatTextView(this.b, null);
                LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, -1);
                layoutParams3.topMargin = a24.X(4 * dh4.c().getDisplayMetrics().density);
                float f8 = 6;
                layoutParams3.leftMargin = a24.X(dh4.c().getDisplayMetrics().density * f8);
                layoutParams3.rightMargin = a24.X(f8 * dh4.c().getDisplayMetrics().density);
                appCompatTextView3.setLayoutParams(layoutParams3);
                appCompatTextView3.setGravity(1);
                appCompatTextView3.setMaxLines(1);
                appCompatTextView3.setEllipsize(TextUtils.TruncateAt.END);
                appCompatTextView3.setTextColor(km4.y0.r(appCompatTextView3).getText().e);
                nte.r.b(appCompatTextView3, yq4.b);
                return appCompatTextView3;
            case 27:
                AppCompatImageView appCompatImageView = new AppCompatImageView(this.b, null);
                appCompatImageView.setId(qhc.k);
                re3 re3Var = new re3(0, 0);
                re3Var.t = 0;
                re3Var.i = 0;
                re3Var.v = 0;
                re3Var.l = 0;
                appCompatImageView.setLayoutParams(re3Var);
                appCompatImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
                return appCompatImageView;
            case 28:
                ImageView imageView3 = new ImageView(this.b);
                imageView3.setId(qhc.m);
                re3 re3Var2 = new re3(-2, -2);
                int i9 = qhc.n;
                re3Var2.i = i9;
                re3Var2.v = i9;
                re3Var2.l = i9;
                re3Var2.t = i9;
                imageView3.setLayoutParams(re3Var2);
                urd.B(new ac2(i, 0 == true ? 1 : 0, 2), imageView3);
                return imageView3;
            default:
                return new EnhancedVectorDrawable(this.b, l9a.m);
        }
    }

    public /* synthetic */ cc3(Context context, int i) {
        this.a = i;
        this.b = context;
    }
}
