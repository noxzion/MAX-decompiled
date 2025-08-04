package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class bqc implements i13, c25, cr3, m96, dt7, fj7, gw3 {
    public static final bqc a = new bqc();
    public static final ci b = new ci();
    public static final bqc c = new bqc();
    public static final bqc o = new bqc();
    public static final bqc X = new bqc();
    public static final bqc Y = new bqc();
    public static final bqc Z = new bqc();
    public static final bqc w0 = new bqc();
    public static final bqc x0 = new bqc();
    public static final bqc y0 = new bqc();
    public static final bqc z0 = new bqc();
    public static final /* synthetic */ bqc A0 = new bqc();

    public static boolean b(String str, String str2, ArrayList arrayList) {
        if (str2 == null) {
            String strY0 = h0e.y0(31, str);
            int length = strY0.length();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str3 = (String) it.next();
                if (p0e.Q(str3, strY0, false) && str3.length() > length && str3.charAt(length) == '=') {
                    it.remove();
                }
            }
            return false;
        }
        String strY02 = h0e.y0(31, str);
        int length2 = strY02.length();
        String strY03 = h0e.y0(31, str2);
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            String str4 = (String) it2.next();
            if (p0e.Q(str4, strY02, false) && str4.length() > length2 && str4.charAt(length2) == '=') {
                it2.remove();
                if (str4.endsWith(strY03) && str4.length() == strY03.length() + length2 + 1) {
                    arrayList.add(str4);
                    return false;
                }
            }
        }
        arrayList.add(strY02 + '=' + strY03);
        while (arrayList.size() > 30) {
            arrayList.remove(0);
        }
        return true;
    }

    @Override // defpackage.fj7
    public void a() {
    }

    @Override // defpackage.dt7
    public Object d(apa apaVar) {
        return apaVar.X0;
    }

    @Override // defpackage.cr3
    public Object l(Task task) throws IOException {
        if (task.h()) {
            return (Bundle) task.f();
        }
        if (Log.isLoggable("Rpc", 3)) {
            "Error making request: ".concat(String.valueOf(task.e()));
        }
        throw new IOException("SERVICE_NOT_AVAILABLE", task.e());
    }

    @Override // defpackage.fj7
    public void load() {
        synchronized (bm3.o) {
            Object obj = bm3.X;
            synchronized (obj) {
                if (bm3.Y) {
                    return;
                }
                long jA = bm3.a();
                synchronized (obj) {
                    bm3.Z = jA;
                    bm3.Y = true;
                }
            }
        }
    }

    @Override // defpackage.i13
    public lbe q(ws8 ws8Var) {
        int iK;
        String strM;
        boolean zM = ws8Var.m();
        hw4 hw4Var = hw4.a;
        if (!zM) {
            return new wj3(hw4Var);
        }
        try {
            iK = jjd.K(ws8Var);
        } catch (Throwable th) {
            udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th);
            Iterator it = uzc.a.iterator();
            while (it.hasNext()) {
                ((ny9) it.next()).getClass();
                ny9.a(th);
            }
            int iT = hr1.t(m4b.a);
            if (iT != 0) {
                if (iT != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                throw th;
            }
            iK = 0;
        }
        if (iK == 0) {
            return new wj3(hw4Var);
        }
        List listC = hw4Var;
        for (int i = 0; i < iK; i++) {
            try {
                strM = jjd.M(ws8Var);
            } catch (Throwable th2) {
                udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th2);
                Iterator it2 = uzc.a.iterator();
                while (it2.hasNext()) {
                    ((ny9) it2.next()).getClass();
                    ny9.a(th2);
                }
                int iT2 = hr1.t(m4b.a);
                if (iT2 != 0) {
                    if (iT2 != 1) {
                        throw new NoWhenBranchMatchedException();
                    }
                    throw th2;
                }
                strM = null;
            }
            if (strM != null) {
                if (strM.equals("contacts")) {
                    try {
                        listC = zy.c(ws8Var);
                    } catch (Throwable th3) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th3);
                        Iterator it3 = uzc.a.iterator();
                        while (it3.hasNext()) {
                            ((ny9) it3.next()).getClass();
                            ny9.a(th3);
                        }
                        int iT3 = hr1.t(m4b.a);
                        if (iT3 != 0) {
                            if (iT3 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th3;
                        }
                        listC = hw4Var;
                    }
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th4) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th4);
                        Iterator it4 = uzc.a.iterator();
                        while (it4.hasNext()) {
                            ((ny9) it4.next()).getClass();
                            ny9.a(th4);
                        }
                        int iT4 = hr1.t(m4b.a);
                        if (iT4 != 0) {
                            if (iT4 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th4;
                        }
                    }
                }
            }
        }
        return new wj3(listC);
    }
}
