package defpackage;

import ru.ok.tamtam.util.HandledException;

/* loaded from: classes2.dex */
public final class o1d extends c0d {
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final luf w0;

    public o1d(t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, luf lufVar) {
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = t97Var4;
        this.Y = t97Var5;
        this.Z = t97Var6;
        this.w0 = lufVar;
    }

    public static void y(luf lufVar) {
        lufVar.a(new o1d(lufVar.a, lufVar.d, lufVar.b, lufVar.e, lufVar.f, lufVar.g, lufVar));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:40|(2:42|(1:48))|49|(1:51)(1:52)|(9:54|55|56|(1:58)(1:59)|60|(1:62)(1:63)|(1:65)|81|114)(1:66)|67|106|68|69|72|(2:74|(2:76|113)(1:78))(1:(1:80)(6:82|(1:84)|85|(1:87)(1:88)|89|(1:91)(1:92)))|81|114) */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x022b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x022c, code lost:
    
        r8 = new java.lang.StringBuilder();
        r8.append("failed to execute onPreExecute method for task ");
        r15 = r10;
        r8.append(r13.f.getId());
        r8.append(" type ");
        r8.append(r13.f.getType());
        r8 = r8.toString();
        defpackage.udd.s("o1d", r8, r0);
        z(r13.f);
        r9 = (defpackage.g15) r2.getValue();
        r10 = new ru.ok.tamtam.util.HandledException(r8, r0);
        r8 = true;
        ((defpackage.r4a) r9).c(r10, true);
        r0 = 3;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c0d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x() {
        /*
            Method dump skipped, instructions count: 878
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o1d.x():void");
    }

    public final void z(tna tnaVar) {
        try {
            tnaVar.f();
        } catch (Throwable th) {
            ((r4a) ((g15) this.o.getValue())).c(new HandledException("failed to execute onMaxFailCount method for task " + tnaVar.getId() + " type " + tnaVar.getType(), th), true);
        }
    }
}
