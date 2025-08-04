package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import org.webrtc.EglBase;
import org.webrtc.NativeDoubleArrayConsumer;

/* loaded from: classes.dex */
public final class bd4 implements j26 {
    public static bd4 Z;
    public Object X;
    public Object Y;
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public Object o;

    public bd4() {
        this.a = 0;
        this.b = new Object();
        this.Y = new re(14, this);
        this.o = new ArrayList();
        this.X = new ArrayList();
        this.c = new Handler(Looper.getMainLooper());
    }

    public static bd4 c(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        bd4 bd4Var = new bd4(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) bd4Var.X)) {
            try {
                ((ArrayDeque) bd4Var.X).clear();
                String string = ((SharedPreferences) bd4Var.b).getString((String) bd4Var.c, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) bd4Var.o)) {
                    String[] strArrSplit = string.split((String) bd4Var.o, -1);
                    int length = strArrSplit.length;
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) bd4Var.X).add(str);
                        }
                    }
                }
            } finally {
            }
        }
        return bd4Var;
    }

    public static synchronized bd4 d() {
        try {
            if (Z == null) {
                Z = new bd4();
            }
        } catch (Throwable th) {
            throw th;
        }
        return Z;
    }

    public void a(ls4 ls4Var, js4 js4Var, boolean z) {
        tic.b((pn1) this.Y);
        mbe mbeVar = (mbe) this.c;
        Resources resources = (Resources) this.b;
        dhd dhdVarF = (js4Var == null || !js4Var.o) ? ((i6g) this.o).f(resources, mbeVar) : ((i6g) this.X).f(resources, mbeVar);
        pn1 pn1Var = new pn1(new q34(this, ls4Var, js4Var, z, 3), 2, new ss8(16, this));
        dhdVarF.k(pn1Var);
        this.Y = pn1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x002b  */
    @Override // defpackage.j26
    /* renamed from: apply */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo45apply(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 193
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd4.mo45apply(java.lang.Object):java.lang.Object");
    }

    public void b(ad4 ad4Var) {
        synchronized (this.b) {
            ((ArrayList) this.o).remove(ad4Var);
        }
    }

    public String toString() {
        switch (this.a) {
            case 3:
                StringBuilder sb = new StringBuilder();
                sb.append("FontRequest {mProviderAuthority: " + ((String) this.b) + ", mProviderPackage: " + ((String) this.c) + ", mQuery: " + ((String) this.o) + ", mCertificates:");
                int i = 0;
                while (true) {
                    List list = (List) this.X;
                    if (i >= list.size()) {
                        sb.append("}mCertificatesArray: 0");
                        return sb.toString();
                    }
                    sb.append(" [");
                    List list2 = (List) list.get(i);
                    for (int i2 = 0; i2 < list2.size(); i2++) {
                        sb.append(" \"");
                        sb.append(Base64.encodeToString((byte[]) list2.get(i2), 0));
                        sb.append("\"");
                    }
                    sb.append(" ]");
                    i++;
                }
            default:
                return super.toString();
        }
    }

    public bd4(u16 u16Var, ge0 ge0Var, i26 i26Var, qmc qmcVar, u16 u16Var2) {
        this.a = 6;
        this.b = u16Var;
        this.c = ge0Var;
        this.o = i26Var;
        this.X = qmcVar;
        this.Y = u16Var2;
    }

    public bd4(gx0 gx0Var, ocd ocdVar, xwb xwbVar, gvf gvfVar, bi biVar, cc9 cc9Var, EglBase eglBase) {
        this.a = 1;
        this.b = xwbVar;
        this.c = biVar;
        h2d h2dVar = new h2d(1);
        this.o = h2dVar;
        nu7 nu7Var = new nu7();
        nu7Var.a = biVar;
        nu7Var.b = nu7.c;
        this.X = nu7Var;
        CopyOnWriteArraySet copyOnWriteArraySet = new CopyOnWriteArraySet();
        this.Y = new pi(this, new smc(14), biVar, eglBase, h2dVar);
        rgc rgcVar = new rgc(1, this);
        if (!hhd.f((NativeDoubleArrayConsumer.Consumer) nu7Var.b, rgcVar)) {
            nu7Var.b = rgcVar;
            ((AtomicInteger) h2dVar.Z).set(0);
        }
        copyOnWriteArraySet.add(new gf6(this));
    }

    public bd4(Context context, Resources resources, mbe mbeVar, i6g i6gVar, i6g i6gVar2) {
        this.a = 4;
        this.b = resources;
        this.c = mbeVar;
        this.o = i6gVar;
        this.X = i6gVar2;
    }

    public bd4(String str, String str2, String str3, List list) {
        this.a = 3;
        str.getClass();
        this.b = str;
        str2.getClass();
        this.c = str2;
        this.o = str3;
        list.getClass();
        this.X = list;
        this.Y = str + "-" + str2 + "-" + str3;
    }

    public bd4(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = 5;
        this.X = new ArrayDeque();
        this.b = sharedPreferences;
        this.c = "topic_operation_queue";
        this.o = ",";
        this.Y = scheduledThreadPoolExecutor;
    }

    public bd4(String str) {
        this.a = 2;
        this.b = hw4.a;
        this.o = new ArrayList();
        new HashSet();
        this.X = new ArrayList();
        this.c = new ArrayList();
        this.Y = new ArrayList();
    }
}
