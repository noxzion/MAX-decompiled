package defpackage;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.PathInterpolator;
import java.util.ArrayList;
import java.util.Objects;
import java.util.WeakHashMap;

/* loaded from: classes.dex */
public abstract class eaf {
    public static WeakHashMap a;
    public static final int[] b = {wpb.accessibility_custom_action_0, wpb.accessibility_custom_action_1, wpb.accessibility_custom_action_2, wpb.accessibility_custom_action_3, wpb.accessibility_custom_action_4, wpb.accessibility_custom_action_5, wpb.accessibility_custom_action_6, wpb.accessibility_custom_action_7, wpb.accessibility_custom_action_8, wpb.accessibility_custom_action_9, wpb.accessibility_custom_action_10, wpb.accessibility_custom_action_11, wpb.accessibility_custom_action_12, wpb.accessibility_custom_action_13, wpb.accessibility_custom_action_14, wpb.accessibility_custom_action_15, wpb.accessibility_custom_action_16, wpb.accessibility_custom_action_17, wpb.accessibility_custom_action_18, wpb.accessibility_custom_action_19, wpb.accessibility_custom_action_20, wpb.accessibility_custom_action_21, wpb.accessibility_custom_action_22, wpb.accessibility_custom_action_23, wpb.accessibility_custom_action_24, wpb.accessibility_custom_action_25, wpb.accessibility_custom_action_26, wpb.accessibility_custom_action_27, wpb.accessibility_custom_action_28, wpb.accessibility_custom_action_29, wpb.accessibility_custom_action_30, wpb.accessibility_custom_action_31};
    public static final o9f c = new o9f();
    public static final q9f d = new q9f();

    public static zbf a(View view) {
        if (a == null) {
            a = new WeakHashMap();
        }
        zbf zbfVar = (zbf) a.get(view);
        if (zbfVar != null) {
            return zbfVar;
        }
        zbf zbfVar2 = new zbf(view);
        a.put(view, zbfVar2);
        return zbfVar2;
    }

    public static nsf b(View view, nsf nsfVar) {
        WindowInsets windowInsetsE = nsfVar.e();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsA = r9f.a(view, windowInsetsE);
            if (!windowInsetsA.equals(windowInsetsE)) {
                return nsf.f(view, windowInsetsA);
            }
        }
        return nsfVar;
    }

    public static ArrayList c(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(wpb.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(wpb.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] d(View view) {
        return Build.VERSION.SDK_INT >= 31 ? baf.a(view) : (String[]) view.getTag(wpb.tag_on_receive_content_mime_types);
    }

    public static void e(View view, int i) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z = y9f.b(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i);
                if (z) {
                    accessibilityEventObtain.getText().add(y9f.b(view));
                    if (view.getImportantForAccessibility() == 0) {
                        view.setImportantForAccessibility(1);
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i != 32) {
                if (view.getParent() != null) {
                    try {
                        view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i);
                        return;
                    } catch (AbstractMethodError unused) {
                        view.getParent().getClass();
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            accessibilityEventObtain2.setContentChangeTypes(i);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(y9f.b(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static nsf f(View view, nsf nsfVar) {
        WindowInsets windowInsetsE = nsfVar.e();
        if (windowInsetsE != null) {
            WindowInsets windowInsetsB = r9f.b(view, windowInsetsE);
            if (!windowInsetsB.equals(windowInsetsE)) {
                return nsf.f(view, windowInsetsB);
            }
        }
        return nsfVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static xp3 g(View view, xp3 xp3Var) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Objects.toString(xp3Var);
            view.getClass();
            view.getId();
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return baf.b(view, xp3Var);
        }
        rx9 rx9Var = (rx9) view.getTag(wpb.tag_on_receive_content_listener);
        sx9 sx9Var = c;
        if (rx9Var == null) {
            if (view instanceof sx9) {
                sx9Var = (sx9) view;
            }
            return sx9Var.b(xp3Var);
        }
        xp3 xp3VarA = rx9Var.a(view, xp3Var);
        if (xp3VarA == null) {
            return null;
        }
        if (view instanceof sx9) {
            sx9Var = (sx9) view;
        }
        return sx9Var.b(xp3VarA);
    }

    public static void h(View view, int i) {
        ArrayList arrayListC = c(view);
        for (int i2 = 0; i2 < arrayListC.size(); i2++) {
            if (((g4) arrayListC.get(i2)).a() == i) {
                arrayListC.remove(i2);
                return;
            }
        }
    }

    public static void i(View view, g4 g4Var, v4 v4Var) {
        if (v4Var == null) {
            h(view, g4Var.a());
            e(view, 0);
            return;
        }
        g4 g4Var2 = new g4(null, g4Var.b, null, v4Var, g4Var.c);
        View.AccessibilityDelegate accessibilityDelegateA = z9f.a(view);
        b4 b4Var = accessibilityDelegateA == null ? null : accessibilityDelegateA instanceof a4 ? ((a4) accessibilityDelegateA).a : new b4(accessibilityDelegateA);
        if (b4Var == null) {
            b4Var = new b4();
        }
        j(view, b4Var);
        h(view, g4Var2.a());
        c(view).add(g4Var2);
        e(view, 0);
    }

    public static void j(View view, b4 b4Var) {
        if (b4Var == null && (z9f.a(view) instanceof a4)) {
            b4Var = new b4();
        }
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
        view.setAccessibilityDelegate(b4Var == null ? null : b4Var.b);
    }

    public static void k(View view, CharSequence charSequence) {
        new p9f(wpb.tag_accessibility_pane_title, CharSequence.class, 8, 28, 0).g(view, charSequence);
        q9f q9fVar = d;
        if (charSequence == null) {
            q9fVar.a.remove(view);
            view.removeOnAttachStateChangeListener(q9fVar);
            view.getViewTreeObserver().removeOnGlobalLayoutListener(q9fVar);
        } else {
            q9fVar.a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(q9fVar);
            if (view.isAttachedToWindow()) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(q9fVar);
            }
        }
    }

    public static void l(View view, u12 u12Var) {
        if (Build.VERSION.SDK_INT >= 30) {
            view.setWindowInsetsAnimationCallback(u12Var != null ? new xrf(u12Var) : null);
            return;
        }
        PathInterpolator pathInterpolator = wrf.e;
        Object tag = view.getTag(wpb.tag_on_apply_window_listener);
        if (u12Var == null) {
            view.setTag(wpb.tag_window_insets_animation_callback, null);
            if (tag == null) {
                view.setOnApplyWindowInsetsListener(null);
                return;
            }
            return;
        }
        View.OnApplyWindowInsetsListener vrfVar = new vrf(view, u12Var);
        view.setTag(wpb.tag_window_insets_animation_callback, vrfVar);
        if (tag == null) {
            view.setOnApplyWindowInsetsListener(vrfVar);
        }
    }
}
