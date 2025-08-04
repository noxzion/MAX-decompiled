package defpackage;

import android.content.Context;
import android.text.Layout;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.internal.ContextScope;

/* loaded from: classes2.dex */
public final class sw8 {
    public final Context a;
    public final t97 c;
    public final t97 d;
    public final t97 e;
    public final ContextScope h;
    public final r7e i;
    public final String b = sw8.class.getName();
    public final r7e f = new r7e(new jw8(100, 0));
    public final ConcurrentHashMap g = new ConcurrentHashMap();

    public sw8(pae paeVar, ua3 ua3Var, t97 t97Var, t97 t97Var2, t97 t97Var3, Context context) {
        this.a = context;
        this.c = t97Var;
        this.d = t97Var2;
        this.e = t97Var3;
        this.h = n1g.a(((n3a) paeVar).a());
        this.i = new r7e(new z65(6, t97Var));
        ua3Var.a(ua3.c | ua3.d, new kw8(0, this));
    }

    public static qs8 c(sw8 sw8Var, i22 i22Var, xm8 xm8Var, boolean z) {
        sw8Var.getClass();
        mw8 mw8Var = new mw8(i22Var, xm8Var, false);
        kr7 kr7Var = (kr7) sw8Var.f.getValue();
        Object objC = kr7Var.c(mw8Var);
        if (objC == null) {
            objC = sw8Var.a(i22Var, xm8Var, null, false);
            kr7Var.d(mw8Var, objC);
        }
        s97 s97Var = (s97) objC;
        return z ? s97Var.a : s97Var.b;
    }

    public final s97 a(final i22 i22Var, final xm8 xm8Var, final CharSequence charSequence, final boolean z) {
        Iterable<xm8> iterableSingletonList;
        r7e r7eVar;
        mw8 mw8Var = new mw8(i22Var, xm8Var, z);
        ((oda) ((pge) this.d.getValue())).getClass();
        sq8 sq8Var = xm8Var.c;
        if (sq8Var == null || sq8Var.a != 1) {
            iterableSingletonList = hw4.a;
        } else {
            xm8 xm8VarA = sq8Var.c;
            if (xm8VarA.a() != null) {
                xm8VarA = xm8VarA.a();
            }
            iterableSingletonList = Collections.singletonList(new nda(xm8VarA.a, xm8VarA.b, xm8VarA.c, xm8VarA.o, xm8VarA.X, xm8VarA.Y, xm8VarA.Z, xm8VarA.w0));
        }
        for (xm8 xm8Var2 : iterableSingletonList) {
            if (xm8Var2 != xm8Var) {
                a(i22Var, xm8Var2, null, true);
            }
        }
        r7e r7eVar2 = this.f;
        s97 s97Var = (s97) ((kr7) r7eVar2.getValue()).c(mw8Var);
        t97 t97Var = this.c;
        final int iB = ((p0a) ((jr0) t97Var.getValue())).b();
        final int iB2 = ((p0a) ((jr0) t97Var.getValue())).b();
        final int i = 0;
        r7e r7eVar3 = new r7e(new s16(this) { // from class: lw8
            public final /* synthetic */ sw8 b;

            {
                this.b = this;
            }

            @Override // defpackage.s16
            public final Object invoke() {
                switch (i) {
                }
                return this.b.b(i22Var, xm8Var, iB, charSequence, z);
            }
        });
        boolean z2 = iB == iB2;
        if (z2) {
            r7eVar = r7eVar3;
        } else {
            final int i2 = 1;
            r7eVar = r7eVar3;
            r7eVar3 = new r7e(new s16(this) { // from class: lw8
                public final /* synthetic */ sw8 b;

                {
                    this.b = this;
                }

                @Override // defpackage.s16
                public final Object invoke() {
                    switch (i2) {
                    }
                    return this.b.b(i22Var, xm8Var, iB2, charSequence, z);
                }
            });
        }
        boolean z3 = this.a.getResources().getConfiguration().orientation == 1;
        ContextScope contextScope = this.h;
        if (s97Var != null) {
            qs8 qs8Var = s97Var.b;
            if (z2 || z3) {
                Layout layout = (Layout) r7eVar.getValue();
                qs8 qs8Var2 = s97Var.a;
                qs8Var2.b(layout);
                if (qs8Var2 != qs8Var) {
                    xs7.E(contextScope, null, null, new nw8(s97Var, r7eVar3, null), 3);
                }
            } else {
                qs8Var.b((Layout) r7eVar3.getValue());
                xs7.E(contextScope, null, null, new ow8(s97Var, r7eVar, null), 3);
            }
            return s97Var;
        }
        qs8 qs8Var3 = new qs8(i22Var, xm8Var, r7eVar);
        qs8 qs8Var4 = z2 ? qs8Var3 : new qs8(i22Var, xm8Var, r7eVar3);
        s97 s97Var2 = new s97(qs8Var3, qs8Var4);
        ((kr7) r7eVar2.getValue()).d(mw8Var, s97Var2);
        if (z2 || z3) {
            qs8Var3.b((Layout) r7eVar.getValue());
            if (qs8Var3 != qs8Var4) {
                xs7.E(contextScope, null, null, new pw8(s97Var2, r7eVar3, null), 3);
            }
        } else {
            qs8Var4.b((Layout) r7eVar3.getValue());
            xs7.E(contextScope, null, null, new qw8(s97Var2, r7eVar, null), 3);
        }
        return s97Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011a A[PHI: r8
  0x011a: PHI (r8v16 int) = (r8v10 int), (r8v12 int) binds: [B:45:0x0118, B:54:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0255  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.text.Layout b(defpackage.i22 r26, defpackage.xm8 r27, int r28, java.lang.CharSequence r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 1219
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sw8.b(i22, xm8, int, java.lang.CharSequence, boolean):android.text.Layout");
    }
}
