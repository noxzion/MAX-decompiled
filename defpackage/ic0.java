package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.my.tracker.obfuscated.d;
import com.my.tracker.obfuscated.p0;

/* loaded from: classes2.dex */
public final /* synthetic */ class ic0 implements of3, ou9, r3e, lh7, tx9 {
    public final /* synthetic */ Object a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ ic0(lc0 lc0Var, String str, int i, Context context) {
        this.a = lc0Var;
        this.o = str;
        this.b = i;
        this.c = context;
    }

    @Override // defpackage.tx9
    public void a(Object obj) {
        int i = this.b;
        p0 p0Var = (p0) this.a;
        ((d) this.o).a(i, p0Var, (String) this.c, (np) obj);
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Drawable drawableC = ((lc0) this.a).c((Context) this.c);
        int i = this.b;
        drawableC.setBounds(0, 0, i, i);
        drawableC.draw((Canvas) this.o);
    }

    @Override // defpackage.ou9
    public void d(at9 at9Var) {
        String str = (String) this.o;
        lc0 lc0Var = (lc0) this.a;
        ur6 ur6VarD = ur6.d(lc0Var.b(str));
        int i = this.b;
        ur6VarD.d = i <= 0 ? null : new hbc(0.0f, i, i, 12);
        ur6VarD.g = rr6.a;
        ur6VarD.l = new pha(false);
        g0 g0VarA = a06.u().a(ur6VarD.a(), null);
        g0VarA.m(new kc0(at9Var, lc0Var, (Context) this.c, g0VarA), xn1.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01f1  */
    @Override // defpackage.r3e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object get() {
        /*
            Method dump skipped, instructions count: 839
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic0.get():java.lang.Object");
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        hd hdVar = (hd) obj;
        hdVar.getClass();
        hdVar.B((gd) this.o, (jya) this.a, (jya) this.c, this.b);
    }

    public /* synthetic */ ic0(Object obj, int i, Object obj2, Object obj3) {
        this.o = obj;
        this.b = i;
        this.a = obj2;
        this.c = obj3;
    }

    public /* synthetic */ ic0(Object obj, Object obj2, Object obj3, int i) {
        this.o = obj;
        this.a = obj2;
        this.c = obj3;
        this.b = i;
    }
}
