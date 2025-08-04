package defpackage;

import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class y9f {
    public static void a(View view, daf dafVar) {
        kgd kgdVar = (kgd) view.getTag(wpb.tag_unhandled_key_listeners);
        if (kgdVar == null) {
            kgdVar = new kgd();
            view.setTag(wpb.tag_unhandled_key_listeners, kgdVar);
        }
        Objects.requireNonNull(dafVar);
        View.OnUnhandledKeyEventListener x9fVar = new x9f();
        kgdVar.put(dafVar, x9fVar);
        view.addOnUnhandledKeyEventListener(x9fVar);
    }

    public static CharSequence b(View view) {
        return view.getAccessibilityPaneTitle();
    }

    public static boolean c(View view) {
        return view.isAccessibilityHeading();
    }

    public static boolean d(View view) {
        return view.isScreenReaderFocusable();
    }

    public static void e(View view, daf dafVar) {
        View.OnUnhandledKeyEventListener onUnhandledKeyEventListener;
        kgd kgdVar = (kgd) view.getTag(wpb.tag_unhandled_key_listeners);
        if (kgdVar == null || (onUnhandledKeyEventListener = (View.OnUnhandledKeyEventListener) kgdVar.get(dafVar)) == null) {
            return;
        }
        view.removeOnUnhandledKeyEventListener(onUnhandledKeyEventListener);
    }

    public static <T> T f(View view, int i) {
        return (T) view.requireViewById(i);
    }

    public static void g(View view, boolean z) {
        view.setAccessibilityHeading(z);
    }

    public static void h(View view, CharSequence charSequence) {
        view.setAccessibilityPaneTitle(charSequence);
    }

    public static void i(View view, ob0 ob0Var) {
        view.setAutofillId(null);
    }

    public static void j(View view, boolean z) {
        view.setScreenReaderFocusable(z);
    }
}
