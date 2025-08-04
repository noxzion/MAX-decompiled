package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class baf {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static xp3 b(View view, xp3 xp3Var) {
        ContentInfo contentInfoI = xp3Var.a.i();
        Objects.requireNonNull(contentInfoI);
        ContentInfo contentInfoM = p20.m(contentInfoI);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoM ? xp3Var : new xp3(new lv1(contentInfoPerformReceiveContent));
    }

    public static void c(View view, String[] strArr, rx9 rx9Var) {
        if (rx9Var == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new caf(rx9Var));
        }
    }
}
