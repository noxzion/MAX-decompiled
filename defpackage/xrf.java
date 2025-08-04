package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes.dex */
public final class xrf extends WindowInsetsAnimation$Callback {
    public final u12 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public xrf(u12 u12Var) {
        super(u12Var.a);
        this.d = new HashMap();
        this.a = u12Var;
    }

    public final asf a(WindowInsetsAnimation windowInsetsAnimation) {
        asf asfVar = (asf) this.d.get(windowInsetsAnimation);
        if (asfVar == null) {
            asfVar = new asf(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                asfVar.a = new yrf(windowInsetsAnimation);
            }
            this.d.put(windowInsetsAnimation, asfVar);
        }
        return asfVar;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.b(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.c(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationL = hia.l(list.get(size));
            asf asfVarA = a(windowInsetsAnimationL);
            asfVarA.a.d(windowInsetsAnimationL.getFraction());
            this.c.add(asfVarA);
        }
        return this.a.d(nsf.f(null, windowInsets), this.b).e();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        s5c s5cVarE = this.a.e(a(windowInsetsAnimation), new s5c(bounds));
        s5cVarE.getClass();
        hia.p();
        return hia.j(((qy6) s5cVarE.b).d(), ((qy6) s5cVarE.c).d());
    }
}
