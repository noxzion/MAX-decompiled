package defpackage;

import android.text.TextUtils;
import androidx.preference.EditTextPreference;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.NoWhenBranchMatchedException;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class om3 implements o20, i83, i13, hl0, z1b, i75, nw9, fod {
    public static om3 Y;
    public static final om3 a = new om3();
    public static final om3 b = new om3();
    public static final om3 c = new om3();
    public static final om3 o = new om3();
    public static final om3 X = new om3();

    public static final long c(long j, Long l) {
        if (l != null) {
            return j - l.longValue();
        }
        return -1L;
    }

    public static int f(int i) {
        switch (i) {
            case 5:
                return 80000;
            case 6:
            case 18:
                return 768000;
            case 7:
                return 192000;
            case 8:
                return 2250000;
            case 9:
                return 40000;
            case 10:
                return 100000;
            case 11:
                return 16000;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return 7000;
            case 13:
            default:
                throw new IllegalArgumentException();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return 3062500;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return 8000;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return 256000;
            case LangUtils.HASH_SEED /* 17 */:
                return 336000;
        }
    }

    @Override // defpackage.i75
    /* renamed from: B */
    public bpe mo130B(int i, int i2) {
        return new qh4();
    }

    @Override // defpackage.i75
    public void M(vtc vtcVar) {
    }

    @Override // defpackage.hl0
    public long a(long j) {
        return j;
    }

    @Override // defpackage.fod
    public long b(long j) {
        return j;
    }

    public g55[] d(e55[] e55VarArr, cf0 cf0Var) {
        int i;
        g55 g9Var;
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= e55VarArr.length) {
                break;
            }
            e55 e55Var = e55VarArr[i4];
            if (e55Var == null || e55Var.b.length <= 1) {
                arrayList.add(null);
            } else {
                ts6 ts6VarI = ws6.i();
                ts6VarI.d(new e9(0L, 0L));
                arrayList.add(ts6VarI);
            }
            i4++;
        }
        int length = e55VarArr.length;
        long[][] jArr = new long[length][];
        for (int i5 = 0; i5 < e55VarArr.length; i5++) {
            e55 e55Var2 = e55VarArr[i5];
            if (e55Var2 == null) {
                jArr[i5] = new long[0];
            } else {
                int[] iArr = e55Var2.b;
                jArr[i5] = new long[iArr.length];
                for (int i6 = 0; i6 < iArr.length; i6++) {
                    long j = e55Var2.a.d[iArr[i6]].i;
                    long[] jArr2 = jArr[i5];
                    if (j == -1) {
                        j = 0;
                    }
                    jArr2[i6] = j;
                }
                Arrays.sort(jArr[i5]);
            }
        }
        int[] iArr2 = new int[length];
        long[] jArr3 = new long[length];
        for (int i7 = 0; i7 < length; i7++) {
            long[] jArr4 = jArr[i7];
            jArr3[i7] = jArr4.length == 0 ? 0L : jArr4[0];
        }
        g9.v(arrayList, jArr3);
        ia9 ia9VarG = og0.H().e().g();
        int i8 = 0;
        while (i8 < length) {
            long[] jArr5 = jArr[i8];
            if (jArr5.length <= i) {
                i2 = length;
            } else {
                int length2 = jArr5.length;
                double[] dArr = new double[length2];
                int i9 = i3;
                while (true) {
                    long[] jArr6 = jArr[i8];
                    double dLog = 0.0d;
                    if (i9 >= jArr6.length) {
                        break;
                    }
                    int i10 = length;
                    long j2 = jArr6[i9];
                    if (j2 != -1) {
                        dLog = Math.log(j2);
                    }
                    dArr[i9] = dLog;
                    i9++;
                    length = i10;
                }
                i2 = length;
                int i11 = length2 - 1;
                double d = dArr[i11] - dArr[0];
                int i12 = 0;
                while (i12 < i11) {
                    double d2 = dArr[i12];
                    i12++;
                    ia9VarG.g(Double.valueOf(d == 0.0d ? 1.0d : (((d2 + dArr[i12]) * 0.5d) - dArr[0]) / d), Integer.valueOf(i8));
                }
            }
            i8++;
            length = i2;
            i3 = 0;
            i = 1;
        }
        ws6 ws6VarJ = ws6.j(ia9VarG.h());
        for (int i13 = 0; i13 < ws6VarJ.size(); i13++) {
            int iIntValue = ((Integer) ws6VarJ.get(i13)).intValue();
            int i14 = iArr2[iIntValue] + 1;
            iArr2[iIntValue] = i14;
            jArr3[iIntValue] = jArr[iIntValue][i14];
            g9.v(arrayList, jArr3);
        }
        for (int i15 = 0; i15 < e55VarArr.length; i15++) {
            if (arrayList.get(i15) != null) {
                jArr3[i15] = jArr3[i15] * 2;
            }
        }
        g9.v(arrayList, jArr3);
        ts6 ts6VarI2 = ws6.i();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            ts6 ts6Var = (ts6) arrayList.get(i16);
            ts6VarI2.d(ts6Var == null ? ws6.m() : ts6Var.j());
        }
        e8c e8cVarJ = ts6VarI2.j();
        g55[] g55VarArr = new g55[e55VarArr.length];
        for (int i17 = 0; i17 < e55VarArr.length; i17++) {
            e55 e55Var3 = e55VarArr[i17];
            if (e55Var3 != null) {
                int[] iArr3 = e55Var3.b;
                if (iArr3.length != 0) {
                    if (iArr3.length == 1) {
                        g9Var = new ki5(e55Var3.a, new int[]{iArr3[0]});
                    } else {
                        long j3 = 25000;
                        g9Var = new g9(e55Var3.a, iArr3, cf0Var, 10000, j3, j3, (ws6) e8cVarJ.get(i17));
                    }
                    g55VarArr[i17] = g9Var;
                }
            }
        }
        return g55VarArr;
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        return kjd.r((Executor) uwbVar.f(new pjb(ld0.class, Executor.class)));
    }

    @Override // defpackage.z1b
    public CharSequence k(Preference preference) {
        EditTextPreference editTextPreference = (EditTextPreference) preference;
        editTextPreference.getClass();
        if (!TextUtils.isEmpty(null)) {
            return null;
        }
        return editTextPreference.a.getString(yub.not_set);
    }

    @Override // defpackage.i13
    public lbe q(ws8 ws8Var) {
        int iK;
        String strM;
        int iK2;
        if (!ws8Var.m()) {
            return null;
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
            return null;
        }
        yr yrVar = new yr(0);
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
                if (strM.equals("messagesReactions")) {
                    try {
                        iK2 = jjd.K(ws8Var);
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
                        iK2 = 0;
                    }
                    for (int i2 = 0; i2 < iK2; i2++) {
                        long J = 0;
                        try {
                            J = jjd.J(ws8Var, 0L);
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
                        vr8 vr8VarG = n1g.G(ws8Var);
                        if (vr8VarG != null) {
                            yrVar.put(Long.valueOf(J), vr8VarG);
                        }
                    }
                } else {
                    try {
                        ws8Var.z();
                    } catch (Throwable th5) {
                        udd.S("ServerPayload/PayloadCatching", "payloadCatching catch error", th5);
                        Iterator it5 = uzc.a.iterator();
                        while (it5.hasNext()) {
                            ((ny9) it5.next()).getClass();
                            ny9.a(th5);
                        }
                        int iT5 = hr1.t(m4b.a);
                        if (iT5 != 0) {
                            if (iT5 != 1) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw th5;
                        }
                    }
                }
            }
        }
        return new w89(yrVar);
    }

    @Override // defpackage.i75
    public void w() {
    }
}
