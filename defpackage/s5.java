package defpackage;

import androidx.appcompat.widget.Toolbar;
import java.util.WeakHashMap;

/* loaded from: classes2.dex */
public abstract class s5 extends r5 implements ojd {
    public static final /* synthetic */ int Y0 = 0;

    public mif i0(int i) {
        setContentView(i);
        ci9 ci9Var = new ci9(new mn((im) this), (Toolbar) findViewById(yqb.toolbar));
        ci9Var.c = t();
        mif mifVar = new mif(ci9Var);
        Toolbar toolbar = (Toolbar) mifVar.b;
        if (toolbar != null) {
            xle xleVar = new xle(0, mifVar);
            WeakHashMap weakHashMap = eaf.a;
            t9f.u(toolbar, xleVar);
        }
        return mifVar;
    }
}
