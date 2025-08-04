package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.camera.video.internal.encoder.EncodeException;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class s59 implements j26, of3, i83, i13, ix4, v1b, z1b, gg9, tab, lw9, gu3 {
    public static s59 Y;
    public static final s59 a = new s59();
    public static final s59 b = new s59();
    public static final s59 c = new s59();
    public static final s59 o = new s59();
    public static final s59 X = new s59();

    public static uu0 a(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(str).toString());
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (vx3.b(str.charAt(i2 + 1)) + (vx3.b(str.charAt(i2)) << 4));
        }
        return new uu0(bArr);
    }

    public static uu0 l(String str) {
        uu0 uu0Var = new uu0(str.getBytes(e22.a));
        uu0Var.b = str;
        return uu0Var;
    }

    public static uu0 s(byte[] bArr) {
        int length = bArr.length;
        oyb.i(bArr.length, 0, length);
        return new uu0(cs.T(0, bArr, length));
    }

    public static bp8 t(int i) {
        Object next;
        Iterator it = bp8.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((bp8) next).a == i) {
                break;
            }
        }
        bp8 bp8Var = (bp8) next;
        if (bp8Var != null) {
            return bp8Var;
        }
        throw new IllegalArgumentException(rf0.f(i, "No such value ", " for MessageStatus"));
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        udd.s(gm4.g, "restoreUploadsFromStorage: failed", (Throwable) obj);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        return ((OneMeRoomDatabase) obj).v();
    }

    @Override // defpackage.lw9
    /* renamed from: b */
    public vtc mo129b() {
        return new wc0(-9223372036854775807L);
    }

    @Override // defpackage.lw9
    public void c(long j) {
    }

    @Override // defpackage.tab
    public void d(int i, Serializable serializable) {
    }

    @Override // defpackage.gg9
    public void e(String str) {
        udd.q("Webm", str);
    }

    @Override // defpackage.lw9
    public long f(r74 r74Var) {
        return -1L;
    }

    @Override // defpackage.ix4
    public void g(EncodeException encodeException) {
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return kjd.r((Executor) uwbVar.f(new pjb(zte.class, Executor.class)));
    }

    @Override // defpackage.ix4
    public void i() {
    }

    @Override // defpackage.gg9
    public void j(String str, Throwable th) {
        udd.s("Webm", str, th);
    }

    @Override // defpackage.z1b
    public CharSequence k(Preference preference) {
        ListPreference listPreference = (ListPreference) preference;
        listPreference.getClass();
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return listPreference.a.getString(yub.not_set);
    }

    @Override // defpackage.ix4
    public void m(xw4 xw4Var) {
    }

    public km4 n(Context context) {
        if (km4.z0 == null) {
            synchronized (this) {
                if (km4.z0 == null) {
                    km4.z0 = new km4(context);
                }
            }
        }
        return km4.z0;
    }

    @Override // defpackage.gg9
    public void o(Throwable th) {
        udd.s("Webm", "fail!", th);
    }

    @Override // defpackage.ix4
    public void p(r34 r34Var) {
    }

    @Override // defpackage.i13
    public lbe q(ws8 ws8Var) {
        int iK;
        String strM;
        ArrayList arrayList;
        boolean zM = ws8Var.m();
        hw4 hw4Var = hw4.a;
        if (!zM) {
            return new x2b(hw4Var);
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
            return new x2b(hw4Var);
        }
        ArrayList arrayList2 = new ArrayList();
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
                if (strM.equals("presetAvatars")) {
                    if (ws8Var.n().a() == 7) {
                        arrayList = new ArrayList();
                        int iS0 = ws8Var.s0();
                        for (int i2 = 0; i2 < iS0; i2++) {
                            arrayList.add(n06.z(ws8Var));
                        }
                    } else {
                        ws8Var.z();
                        arrayList = null;
                    }
                    List listT = arrayList != null ? o23.T(arrayList) : null;
                    if (listT == null) {
                        listT = hw4Var;
                    }
                    arrayList2.addAll(listT);
                } else {
                    try {
                        ws8Var.z();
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
                    }
                }
            }
        }
        return new x2b(arrayList2);
    }

    public pda r(View view) {
        return n(view.getContext()).g();
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return true;
    }
}
