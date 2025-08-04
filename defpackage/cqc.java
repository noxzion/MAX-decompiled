package defpackage;

import android.content.Intent;
import android.hardware.camera2.CaptureResult;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.Task;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.apache.http.protocol.HTTP;

/* loaded from: classes2.dex */
public final class cqc implements gu3, jbe, cr3, m96, ws1, dt7, rwa, pz3, gj7 {
    public static final cqc a = new cqc();
    public static final cqc b = new cqc();
    public static final /* synthetic */ cqc c = new cqc();
    public static final /* synthetic */ cqc o = new cqc();
    public static final cqc X = new cqc();
    public static tzc Y = new tzc();
    public static final /* synthetic */ cqc Z = new cqc();

    public static y0c r(String str) {
        String strI = wn6.i("https://player.vimeo.com/video/", str, "/config");
        String strH = rf0.h("https://vimeo.com/", str);
        qw9 qw9Var = new qw9();
        s86 s86Var = new s86();
        s86Var.q(strI);
        ((xe6) s86Var.c).n(HTTP.CONTENT_TYPE, "application/json");
        ((xe6) s86Var.c).n("Referer", strH);
        return qw9Var.b(s86Var.j());
    }

    public static List t(List list, List list2) {
        if (list.isEmpty()) {
            return o23.m0(list2, zo4.b);
        }
        if (list2.isEmpty()) {
            return list;
        }
        lg7 lg7VarC = hwf.c();
        lg7VarC.addAll(list);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            u(lg7VarC, (fp4) it.next());
        }
        if (lg7VarC.getSize() > 15) {
            v87 v87Var = new v87(kxb.a);
            int i = 0;
            while (lg7VarC.getSize() > 14) {
                i += ((fp4) lg7VarC.a(v87Var.nextInt(lg7VarC.getSize()))).c;
            }
            u(lg7VarC, new fp4("unknown", "max_size_exceeded", i));
        }
        return hwf.a(lg7VarC);
    }

    public static void u(lg7 lg7Var, fp4 fp4Var) {
        int i;
        int size = lg7Var.getSize();
        p23.E(lg7Var.getSize(), 0, size);
        int i2 = size - 1;
        int i3 = 0;
        while (true) {
            if (i3 > i2) {
                i = -(i3 + 1);
                break;
            }
            i = (i3 + i2) >>> 1;
            fp4 fp4Var2 = (fp4) lg7Var.get(i);
            int iCompareTo = fp4Var2.a.compareTo(fp4Var.a);
            if (iCompareTo == 0 && (iCompareTo = fp4Var2.b.compareTo(fp4Var.b)) == 0) {
                iCompareTo = 0;
            }
            if (iCompareTo >= 0) {
                if (iCompareTo <= 0) {
                    break;
                } else {
                    i2 = i - 1;
                }
            } else {
                i3 = i + 1;
            }
        }
        if (i < 0) {
            lg7Var.add((-i) - 1, fp4Var);
        } else {
            fp4 fp4Var3 = (fp4) lg7Var.get(i);
            lg7Var.set(i, new fp4(fp4Var3.a, fp4Var3.b, fp4Var3.c + fp4Var.c));
        }
    }

    public static int v(View view) {
        WeakHashMap weakHashMap = eaf.a;
        int minimumHeight = view.getMinimumHeight();
        if (minimumHeight > 0) {
            return minimumHeight;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 1) {
                return v(viewGroup.getChildAt(0));
            }
        }
        return 0;
    }

    @Override // defpackage.gj7
    public void a() {
    }

    @Override // defpackage.rwa
    public boolean b(MotionEvent motionEvent) {
        return false;
    }

    @Override // defpackage.dt7
    public Object d(apa apaVar) {
        return Integer.valueOf(apaVar.Y0);
    }

    @Override // defpackage.ws1
    public s9e e() {
        return s9e.b;
    }

    @Override // defpackage.ws1
    public us1 f() {
        return us1.a;
    }

    @Override // defpackage.ws1
    public int g() {
        return 1;
    }

    @Override // defpackage.ws1
    public long getTimestamp() {
        return -1L;
    }

    @Override // defpackage.pz3
    public List h(long j, rg6 rg6Var, int i, int i2, long j2, long j3) {
        return hw4.a;
    }

    @Override // defpackage.rwa
    public void j(float f, float f2) {
    }

    @Override // defpackage.cr3
    public Object l(Task task) {
        Intent intent = (Intent) ((Bundle) task.f()).getParcelable("notification_data");
        if (intent != null) {
            return new h13(intent);
        }
        return null;
    }

    @Override // defpackage.gj7
    public void load() {
        synchronized (vx3.c) {
            Object obj = vx3.d;
            synchronized (obj) {
                if (vx3.e) {
                    return;
                }
                long jA = vx3.a();
                synchronized (obj) {
                    vx3.f = jA;
                    vx3.e = true;
                }
            }
        }
    }

    @Override // defpackage.ws1
    public ss1 m() {
        return ss1.a;
    }

    @Override // defpackage.jbe
    public long n(int i, long j, float f) {
        long j2;
        if (j <= 0) {
            return System.currentTimeMillis();
        }
        if (i > 10) {
            j2 = 300000;
        } else {
            udd.p("cqc", "errorCount = %d^2 * 3 * 1000", Integer.valueOf(i));
            j2 = i * i * 3000;
        }
        return j2 + j;
    }

    @Override // defpackage.ws1
    public CaptureResult o() {
        return null;
    }

    @Override // defpackage.rwa
    public void q(float f, float f2, int i, int i2, ewa ewaVar) {
    }

    @Override // defpackage.ws1
    public ts1 s() {
        return ts1.a;
    }
}
