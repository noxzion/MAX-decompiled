package defpackage;

import android.os.ConditionVariable;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final /* synthetic */ class wc3 implements Runnable {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ wc3(xq6 xq6Var, String str, wq6 wq6Var) {
        this.a = 6;
        this.b = xq6Var;
        this.c = str;
        this.o = null;
        this.X = wq6Var;
    }

    private final void a() {
        om6 om6VarB;
        byte[] bArr;
        jg8 jg8Var = (jg8) this.b;
        Collection collection = (Collection) this.c;
        ConditionVariable conditionVariable = (ConditionVariable) this.o;
        i3d i3dVar = (i3d) this.X;
        try {
            try {
                nne nneVar = nne.a;
                om6VarB = ((tm6) nne.h.getValue()).b(jg8Var);
            } catch (Exception unused) {
                nne nneVar2 = nne.a;
                nne.b().a((List) collection);
            }
            try {
                int i = om6VarB.b;
                be5 be5Var = (be5) om6VarB.o;
                qr4.s((be5Var == null || (bArr = (byte[]) be5Var.c) == null) ? null : p0e.L(bArr), "CRASH_FREE", null);
                if (i == 200) {
                    i3dVar.a();
                }
                urd.l(om6VarB, null);
            } finally {
            }
        } finally {
            conditionVariable.open();
        }
    }

    private final void b() {
        jhe jheVar = (jhe) this.b;
        xz xzVar = jheVar.l;
        if (xzVar != null) {
            xzVar.h();
            jheVar.l = null;
        }
        ((Surface) this.c).release();
        if (jheVar.g == ((ch7) this.o)) {
            jheVar.g = null;
        }
        if (jheVar.h == ((y4e) this.X)) {
            jheVar.h = null;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x020c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2204
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wc3.run():void");
    }

    public /* synthetic */ wc3(jg8 jg8Var, j3d j3dVar, List list, ConditionVariable conditionVariable, i3d i3dVar) {
        this.a = 14;
        this.b = jg8Var;
        this.c = list;
        this.o = conditionVariable;
        this.X = i3dVar;
    }

    public /* synthetic */ wc3(nxc nxcVar, AtomicBoolean atomicBoolean, yc3 yc3Var, AtomicBoolean atomicBoolean2) {
        this.a = 0;
        this.b = nxcVar;
        this.c = atomicBoolean;
        this.X = yc3Var;
        this.o = atomicBoolean2;
    }

    public /* synthetic */ wc3(tne tneVar, Throwable th, String str) {
        this.a = 17;
        this.b = tneVar;
        this.c = "NON_FATAL";
        this.o = th;
        this.X = str;
    }

    public /* synthetic */ wc3(View view, boolean z, od4 od4Var, ViewGroup viewGroup, View view2, ur3 ur3Var) {
        this.a = 3;
        this.b = view;
        this.c = viewGroup;
        this.o = view2;
        this.X = ur3Var;
    }

    public /* synthetic */ wc3(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.o = obj3;
        this.X = obj4;
    }
}
