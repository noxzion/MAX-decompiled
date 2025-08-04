package defpackage;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import java.io.FileOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* loaded from: classes.dex */
public abstract class m18 {
    public final Object a;
    public Object b;
    public Object c;
    public Object d;

    public m18(t97 t97Var, t97 t97Var2) {
        this.a = t97Var;
        this.b = t97Var2;
        this.c = new AtomicReference(hw4.a);
        this.d = new r7e(new qk8(6, this));
    }

    public void A(int i) {
    }

    public void B(int i) {
    }

    public void C() {
    }

    public void D() {
    }

    public void E(long j) {
    }

    public void F() {
    }

    public void G() throws InterruptedException {
        try {
            wia wiaVarH = H();
            int iIntValue = ((Number) wiaVarH.a).intValue();
            e13 e13Var = (e13) wiaVarH.b;
            if (e13Var == null) {
                if (iIntValue == 0) {
                    dy dyVarB = b();
                    if (dyVarB.c.delete() && dyVarB.d.delete()) {
                        dyVarB.e.delete();
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                String strC = c();
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, strC, "saveProtoToFile " + ((List) ((AtomicReference) this.c).get()).size() + ", " + iIntValue + "bytes", null);
                }
                dy dyVarB2 = b();
                FileOutputStream fileOutputStreamF = dyVarB2.f();
                if (fileOutputStreamF != null) {
                    try {
                        fileOutputStreamF.write((byte[]) e13Var.e0(), 0, iIntValue);
                        dyVarB2.b(fileOutputStreamF);
                    } catch (Throwable th) {
                        dyVarB2.a(fileOutputStreamF);
                        throw th;
                    }
                }
                urd.l(e13Var, null);
            } finally {
            }
        } catch (InterruptedException e) {
            throw e;
        } catch (Throwable th2) {
            udd.s(c(), "failed to save state", th2);
        }
    }

    public wia H() {
        gr8 gr8VarA = a();
        int serializedSize = gr8VarA.getSerializedSize();
        if (serializedSize == 0) {
            return new wia(0, null);
        }
        t54 t54VarA = ((g0b) ((t97) this.b).getValue()).b().a(serializedSize);
        byte[] bArr = (byte[]) t54VarA.e0();
        String strC = c();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, strC, "serializeData: size=" + (bArr.length / LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY) + "kb, bytes.ref=" + bArr + "}", null);
        }
        Arrays.fill(bArr, 0, bArr.length, (byte) 0);
        gr8.toByteArray(gr8VarA, bArr, 0, serializedSize);
        return new wia(Integer.valueOf(serializedSize), t54VarA);
    }

    public void I(nc8 nc8Var, Handler handler) {
        synchronized (this.a) {
            try {
                this.c = new WeakReference(nc8Var);
                fx fxVar = (fx) this.d;
                fx fxVar2 = null;
                if (fxVar != null) {
                    fxVar.removeCallbacksAndMessages(null);
                }
                if (nc8Var != null && handler != null) {
                    fxVar2 = new fx(this, handler.getLooper(), 12);
                }
                this.d = fxVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract gr8 a();

    public abstract dy b();

    public String c() {
        return (String) ((r7e) this.d).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(kotlin.coroutines.Continuation r7) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r7 instanceof defpackage.z49
            if (r0 == 0) goto L13
            r0 = r7
            z49 r0 = (defpackage.z49) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            z49 r0 = new z49
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L39
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            defpackage.wx3.H(r7)
            goto L87
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            m18 r6 = r0.o
            defpackage.wx3.H(r7)
            goto L60
        L39:
            defpackage.wx3.H(r7)
            dy r7 = r6.b()
            r0.o = r6
            r0.Z = r4
            java.lang.Object r2 = r6.a
            t97 r2 = (defpackage.t97) r2
            java.lang.Object r2 = r2.getValue()
            pae r2 = (defpackage.pae) r2
            n3a r2 = (defpackage.n3a) r2
            ju3 r2 = r2.b()
            b59 r4 = new b59
            r4.<init>(r7, r6, r5)
            java.lang.Object r7 = defpackage.xs7.U(r2, r4, r0)
            if (r7 != r1) goto L60
            return r1
        L60:
            byte[] r7 = (byte[]) r7
            if (r7 != 0) goto L67
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L67:
            java.lang.Object r2 = r6.a
            t97 r2 = (defpackage.t97) r2
            java.lang.Object r2 = r2.getValue()
            pae r2 = (defpackage.pae) r2
            n3a r2 = (defpackage.n3a) r2
            ju3 r2 = r2.a()
            a59 r4 = new a59
            r4.<init>(r6, r7, r5)
            r0.o = r5
            r0.Z = r3
            java.lang.Object r7 = defpackage.xs7.U(r2, r4, r0)
            if (r7 != r1) goto L87
            return r1
        L87:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m18.d(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Boolean e(byte[] bArr);

    public void f(c58 c58Var) {
    }

    public void g(c58 c58Var, int i) {
    }

    public void h(String str, Bundle bundle, ResultReceiver resultReceiver) {
    }

    public void i(String str, Bundle bundle) {
    }

    public void j() {
    }

    public boolean k(Intent intent) {
        return false;
    }

    public void l() {
    }

    public void m() {
    }

    public void n(String str, Bundle bundle) {
    }

    public void o(String str, Bundle bundle) {
    }

    public void p(Uri uri, Bundle bundle) {
    }

    public void q() {
    }

    public void r(String str, Bundle bundle) {
    }

    public void s(String str, Bundle bundle) {
    }

    public void t(Uri uri, Bundle bundle) {
    }

    public void u(c58 c58Var) {
    }

    public void v() {
    }

    public void w(long j) {
    }

    public void x(float f) {
    }

    public void y(dyb dybVar) {
    }

    public void z(dyb dybVar) {
    }

    public m18(wd8 wd8Var) {
        this.d = wd8Var;
        this.a = new ArrayList();
    }

    public m18() {
        this.a = new Object();
        this.b = new mc8(this);
        this.c = new WeakReference(null);
    }
}
