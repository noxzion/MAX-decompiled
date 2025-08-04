package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes.dex */
public final class fx extends Handler {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ fx() {
        this.a = 6;
    }

    private final void a(Message message) {
        Set set;
        Set set2;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            v64 v64Var = (v64) this.b;
            if (obj == v64Var.y) {
                if (v64Var.p == 2 || v64Var.i()) {
                    v64Var.y = null;
                    boolean z = obj2 instanceof Exception;
                    nu7 nu7Var = v64Var.c;
                    if (z) {
                        nu7Var.x((Exception) obj2, false);
                        return;
                    }
                    try {
                        v64Var.b.j((byte[]) obj2);
                        nu7Var.b = null;
                        HashSet hashSet = (HashSet) nu7Var.a;
                        ws6 ws6VarJ = ws6.j(hashSet);
                        hashSet.clear();
                        po5 po5VarListIterator = ws6VarJ.listIterator(0);
                        while (po5VarListIterator.hasNext()) {
                            v64 v64Var2 = (v64) po5VarListIterator.next();
                            if (v64Var2.l()) {
                                v64Var2.h(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        nu7Var.x(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        v64 v64Var3 = (v64) this.b;
        if (obj == v64Var3.x && v64Var3.i()) {
            v64Var3.x = null;
            if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                v64Var3.k((Throwable) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (v64Var3.e == 3) {
                    m35 m35Var = v64Var3.b;
                    byte[] bArr2 = v64Var3.w;
                    int i2 = oze.a;
                    m35Var.i(bArr2, bArr);
                    au3 au3Var = v64Var3.i;
                    synchronized (au3Var.b) {
                        set2 = au3Var.o;
                    }
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        ((fo4) it.next()).b();
                    }
                    return;
                }
                byte[] bArrI = v64Var3.b.i(v64Var3.v, bArr);
                int i3 = v64Var3.e;
                if ((i3 == 2 || (i3 == 0 && v64Var3.w != null)) && bArrI != null && bArrI.length != 0) {
                    v64Var3.w = bArrI;
                }
                v64Var3.p = 4;
                au3 au3Var2 = v64Var3.i;
                synchronized (au3Var2.b) {
                    set = au3Var2.o;
                }
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((fo4) it2.next()).a();
                }
            } catch (Exception | NoSuchMethodError e2) {
                v64Var3.k(e2, true);
            }
        }
    }

    private final void b(Message message) {
        Set set;
        Set set2;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 0) {
            u64 u64Var = (u64) this.b;
            if (obj == u64Var.x) {
                if (u64Var.o == 2 || u64Var.i()) {
                    u64Var.x = null;
                    boolean z = obj2 instanceof Exception;
                    qe4 qe4Var = u64Var.c;
                    if (z) {
                        qe4Var.D((Exception) obj2, false);
                        return;
                    }
                    try {
                        u64Var.b.j((byte[]) obj2);
                        qe4Var.c = null;
                        HashSet hashSet = (HashSet) qe4Var.b;
                        ws6 ws6VarJ = ws6.j(hashSet);
                        hashSet.clear();
                        po5 po5VarListIterator = ws6VarJ.listIterator(0);
                        while (po5VarListIterator.hasNext()) {
                            u64 u64Var2 = (u64) po5VarListIterator.next();
                            if (u64Var2.l()) {
                                u64Var2.h(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        qe4Var.D(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i != 1) {
            return;
        }
        u64 u64Var3 = (u64) this.b;
        if (obj == u64Var3.w && u64Var3.i()) {
            u64Var3.w = null;
            if (obj2 instanceof Exception) {
                u64Var3.k((Exception) obj2, false);
                return;
            }
            try {
                byte[] bArr = (byte[]) obj2;
                if (u64Var3.e == 3) {
                    l35 l35Var = u64Var3.b;
                    byte[] bArr2 = u64Var3.v;
                    int i2 = mze.a;
                    l35Var.i(bArr2, bArr);
                    au3 au3Var = u64Var3.i;
                    synchronized (au3Var.b) {
                        set2 = au3Var.o;
                    }
                    Iterator it = set2.iterator();
                    while (it.hasNext()) {
                        ((eo4) it.next()).b();
                    }
                    return;
                }
                byte[] bArrI = u64Var3.b.i(u64Var3.u, bArr);
                int i3 = u64Var3.e;
                if ((i3 == 2 || (i3 == 0 && u64Var3.v != null)) && bArrI != null && bArrI.length != 0) {
                    u64Var3.v = bArrI;
                }
                u64Var3.o = 4;
                au3 au3Var2 = u64Var3.i;
                synchronized (au3Var2.b) {
                    set = au3Var2.o;
                }
                Iterator it2 = set.iterator();
                while (it2.hasNext()) {
                    ((eo4) it2.next()).a();
                }
                return;
            } catch (Exception e2) {
                u64Var3.k(e2, true);
            }
            u64Var3.k(e2, true);
        }
    }

    private final void c(Message message) {
        nc8 nc8Var;
        m18 m18Var;
        fx fxVar;
        if (message.what == 1) {
            synchronized (((m18) this.b).a) {
                nc8Var = (nc8) ((WeakReference) ((m18) this.b).c).get();
                m18Var = (m18) this.b;
                fxVar = (fx) m18Var.d;
            }
            if (nc8Var == null || m18Var != nc8Var.getCallback() || fxVar == null) {
                return;
            }
            nc8Var.a((pd8) message.obj);
            ((m18) this.b).getClass();
            nc8Var.a(null);
        }
    }

    public void d(Runnable runnable) {
        if (Thread.currentThread() == getLooper().getThread()) {
            runnable.run();
        } else {
            post(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0407 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r2v5, types: [hx] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [hx] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void handleMessage(android.os.Message r21) throws android.media.MediaCodec.CryptoException {
        /*
            Method dump skipped, instructions count: 1232
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fx.handleMessage(android.os.Message):void");
    }

    @Override // android.os.Handler
    public boolean sendMessageAtTime(Message message, long j) {
        switch (this.a) {
            case 6:
                Bundle data = message.getData();
                ClassLoader classLoader = j18.class.getClassLoader();
                classLoader.getClass();
                data.setClassLoader(classLoader);
                data.putInt("data_calling_uid", Binder.getCallingUid());
                int callingPid = Binder.getCallingPid();
                if (callingPid > 0) {
                    data.putInt("data_calling_pid", callingPid);
                } else if (!data.containsKey("data_calling_pid")) {
                    data.putInt("data_calling_pid", -1);
                }
                break;
        }
        return super.sendMessageAtTime(message, j);
    }

    public /* synthetic */ fx(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fx(Object obj, Looper looper, int i) {
        super(looper);
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx(aa8 aa8Var) {
        super(Looper.getMainLooper());
        this.a = 7;
        this.b = aa8Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx(Looper looper, nxc nxcVar) {
        super(looper);
        this.a = 13;
        this.b = nxcVar;
    }
}
