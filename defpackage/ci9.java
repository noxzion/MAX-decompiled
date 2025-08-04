package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.widget.Toolbar;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import ru.ok.android.externcalls.analytics.internal.upload.MultiFileUploader;

/* loaded from: classes.dex */
public class ci9 implements at {
    public static ci9 f;
    public final /* synthetic */ int a;
    public int b;
    public Object c;
    public final Object d;
    public final Object e;

    public ci9(ArrayList arrayList, String str, String str2, int i) {
        this.a = 3;
        this.d = arrayList;
        this.e = str;
        this.c = str2;
        this.b = i;
    }

    public static void b(ci9 ci9Var, int i) {
        synchronized (ci9Var.c) {
            try {
                if (ci9Var.b == i) {
                    return;
                }
                ci9Var.b = i;
                Iterator it = ((CopyOnWriteArrayList) ci9Var.e).iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    d54 d54Var = (d54) weakReference.get();
                    if (d54Var != null) {
                        d54Var.a(i);
                    } else {
                        ((CopyOnWriteArrayList) ci9Var.e).remove(weakReference);
                    }
                }
            } finally {
            }
        }
    }

    public static ci9 h(ws8 ws8Var) {
        int i;
        int iK = jjd.K(ws8Var);
        ArrayList arrayList = null;
        if (iK == 0) {
            return null;
        }
        int i2 = 0;
        String strM = null;
        String strM2 = null;
        for (int i3 = 0; i3 < iK; i3++) {
            String strZ0 = ws8Var.z0();
            strZ0.getClass();
            switch (strZ0) {
                case "credential":
                    strM2 = jjd.M(ws8Var);
                    break;
                case "username":
                    strM = jjd.M(ws8Var);
                    break;
                case "urls":
                    int iD = jjd.D(ws8Var);
                    ArrayList arrayList2 = new ArrayList(iD);
                    for (int i4 = 0; i4 < iD; i4++) {
                        arrayList2.add(jjd.M(ws8Var));
                    }
                    if (arrayList2.isEmpty()) {
                        i = 1;
                        i2 = i;
                        arrayList = arrayList2;
                    } else {
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            if (str.startsWith("stun:") || str.startsWith("stuns:")) {
                                i = 3;
                                i2 = i;
                                arrayList = arrayList2;
                                break;
                            } else if (str.startsWith("turn:") || str.startsWith("turns:")) {
                                i = 2;
                                i2 = i;
                                arrayList = arrayList2;
                            }
                        }
                        i = 1;
                        i2 = i;
                        arrayList = arrayList2;
                    }
                    break;
                default:
                    ws8Var.z();
                    break;
            }
        }
        return new ci9(arrayList, strM, strM2, i2);
    }

    @Override // defpackage.at
    public int a(ii5 ii5Var) {
        if (this.b == 2) {
            n45 n45Var = (n45) this.c;
            ii5Var.b = Math.min((int) ((n45Var.k() * 100) / n45Var.c()), 99);
        }
        return this.b;
    }

    public bya c() {
        return new bya((String) this.d, (CharSequence) this.e, this.b, (Bundle) this.c);
    }

    public Object d() {
        Object objRemoveLast;
        synchronized (this.c) {
            objRemoveLast = ((ArrayDeque) this.d).removeLast();
        }
        return objRemoveLast;
    }

    @Override // defpackage.at
    public zs6 e() {
        jn jnVar = new jn(4);
        jg8 jg8Var = (jg8) this.e;
        String str = (String) jg8Var.b;
        if (str != null) {
            jnVar.I(1, str);
        }
        String str2 = (String) jg8Var.o;
        if (str2 != null) {
            jnVar.I(2, str2);
        }
        return jnVar.k();
    }

    public void f(Object obj) {
        Object objD;
        synchronized (this.c) {
            try {
                objD = ((ArrayDeque) this.d).size() >= this.b ? d() : null;
                ((ArrayDeque) this.d).addFirst(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (((hs1) this.e) == null || objD == null) {
            return;
        }
        ((lr6) objD).close();
    }

    public boolean g() {
        boolean zIsEmpty;
        synchronized (this.c) {
            zIsEmpty = ((ArrayDeque) this.d).isEmpty();
        }
        return zIsEmpty;
    }

    public void i(Bundle bundle) {
        this.c = bundle;
    }

    @Override // defpackage.at
    public void release() {
        ((n45) this.c).release();
        this.b = 0;
    }

    @Override // defpackage.at
    public void start() {
        l68 l68Var = ((gs4) this.d).a;
        n45 n45Var = (n45) this.c;
        n45Var.getClass();
        n45Var.O0(ws6.n(l68Var));
        n45Var.prepare();
        this.b = 1;
    }

    public String toString() {
        switch (this.a) {
            case 3:
                StringBuilder sb = new StringBuilder("{urls=");
                sb.append((List) this.d);
                sb.append(", username='");
                sb.append((String) this.e);
                sb.append("', credential='");
                sb.append((String) this.c);
                sb.append("', type=");
                int i = this.b;
                sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "STUN" : "TURN" : "UNKNOWN");
                sb.append("}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ci9(int i, hs1 hs1Var) {
        this.a = 1;
        this.c = new Object();
        this.b = i;
        this.d = new ArrayDeque(i);
        this.e = hs1Var;
    }

    public ci9(Context context) {
        this.a = 0;
        this.d = new Handler(Looper.getMainLooper());
        this.e = new CopyOnWriteArrayList();
        this.c = new Object();
        this.b = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new an(8, this), intentFilter);
    }

    public ci9(Context context, gs4 gs4Var, qe8 qe8Var, i6g i6gVar, int i, Looper looper, zs zsVar, z7e z7eVar) {
        this.a = 2;
        this.d = gs4Var;
        jg8 jg8Var = new jg8(i6gVar);
        this.e = jg8Var;
        bc4 bc4Var = new bc4(context);
        lb4 lb4Var = new lb4(context);
        lb4Var.z = true;
        lb4Var.M = false;
        bc4Var.b(new nb4(lb4Var));
        d94.l("bufferForPlaybackMs", 250, 0, "0");
        d94.l("bufferForPlaybackAfterRebufferMs", 500, 0, "0");
        d94.l("minBufferMs", 50000, 250, "bufferForPlaybackMs");
        d94.l("minBufferMs", 50000, 500, "bufferForPlaybackAfterRebufferMs");
        d94.l("maxBufferMs", 50000, 50000, "minBufferMs");
        d94 d94Var = new d94(new l34(1), 50000, 50000, 250, 500, false);
        q35 q35Var = new q35(context, new k94(6, new t35(gs4Var.b, gs4Var.c, gs4Var.d, jg8Var, i, zsVar)), new o35(context, 4));
        oyb.k(!q35Var.v);
        q35Var.d = new k94(2, qe8Var);
        oyb.k(!q35Var.v);
        q35Var.e = new k94(3, bc4Var);
        oyb.k(!q35Var.v);
        q35Var.f = new k94(7, d94Var);
        oyb.k(!q35Var.v);
        looper.getClass();
        q35Var.i = looper;
        oyb.k(!q35Var.v);
        q35Var.u = false;
        long j = oze.O() ? MultiFileUploader.UPLOAD_NEXT_INTERVAL : 500L;
        oyb.k(!q35Var.v);
        q35Var.s = j;
        if (z7eVar != z7e.a) {
            oyb.k(!q35Var.v);
            q35Var.b = z7eVar;
        }
        n45 n45VarA = q35Var.a();
        this.c = n45VarA;
        n45VarA.B0.a(new s35(this, zsVar));
        this.b = 0;
    }

    public ci9(mn mnVar, Toolbar toolbar) {
        this.a = 5;
        this.b = yqb.toolbar_title;
        this.d = mnVar;
        this.e = toolbar;
    }

    public ci9(String str, CharSequence charSequence, int i) {
        this.a = 4;
        if (!TextUtils.isEmpty(str)) {
            if (TextUtils.isEmpty(charSequence)) {
                throw new IllegalArgumentException("You must specify a name to build a CustomAction");
            }
            if (i != 0) {
                this.d = str;
                this.e = charSequence;
                this.b = i;
                return;
            }
            throw new IllegalArgumentException("You must specify an icon resource id to build a CustomAction");
        }
        throw new IllegalArgumentException("You must specify an action to build a CustomAction");
    }
}
