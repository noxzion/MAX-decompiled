package defpackage;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public final class caf implements OnReceiveContentListener {
    public final rx9 a;

    public caf(rx9 rx9Var) {
        this.a = rx9Var;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        xp3 xp3Var = new xp3(new lv1(contentInfo));
        xp3 xp3VarA = this.a.a(view, xp3Var);
        if (xp3VarA == null) {
            return null;
        }
        if (xp3VarA == xp3Var) {
            return contentInfo;
        }
        ContentInfo contentInfoI = xp3VarA.a.i();
        Objects.requireNonNull(contentInfoI);
        return p20.m(contentInfoI);
    }
}
