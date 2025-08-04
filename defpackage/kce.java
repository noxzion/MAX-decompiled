package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class kce implements of3, v1b, j26, sfe, kt0, e26, nh7, bre {
    public final /* synthetic */ int a;

    public /* synthetic */ kce(int i) {
        this.a = i;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                udd.n("lce", "retryWhenCommonError: connected");
                break;
            case 1:
            case 4:
            case 5:
            default:
                break;
            case 2:
                udd.n("lce", "retryWhenCommonErrorObs: connected");
                break;
            case 3:
                udd.n("nce", "retryWhenTamHttpError: connected");
                break;
            case 6:
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0387  */
    @Override // defpackage.j26
    /* renamed from: apply */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo45apply(java.lang.Object r52) {
        /*
            Method dump skipped, instructions count: 1224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kce.mo45apply(java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.bre
    public void c(zqe zqeVar, cre creVar, boolean z) {
        switch (this.a) {
            case 27:
                zqeVar.d(creVar);
                break;
            case 28:
                zqeVar.e(creVar);
                break;
            default:
                zqeVar.g(creVar);
                break;
        }
    }

    @Override // defpackage.nh7
    public void d(Object obj, wi5 wi5Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.kt0
    public lt0 e(Bundle bundle) {
        toe toeVar = null;
        switch (this.a) {
            case 11:
                swb.e(bundle.getInt(Integer.toString(0, 36), -1) == 3);
                return bundle.getBoolean(Integer.toString(1, 36), false) ? new tie(bundle.getBoolean(Integer.toString(2, 36), false)) : new tie();
            case Protos.Attaches.Attach.PRESENT /* 12 */:
            case 13:
            case LangUtils.HASH_SEED /* 17 */:
            case 19:
            default:
                Bundle bundle2 = bundle.getBundle(Integer.toString(0, 36));
                if (bundle2 != null) {
                    yc5 yc5Var = vu5.W0;
                    ArrayList parcelableArrayList = bundle2.getParcelableArrayList(Integer.toString(0, 36));
                    po5 po5Var = ws6.b;
                    toeVar = new toe(bundle2.getString(Integer.toString(1, 36), ""), (vu5[]) mt0.n(yc5Var, parcelableArrayList, e8c.X).toArray(new vu5[0]));
                }
                toeVar.getClass();
                int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
                int i = toeVar.a;
                int[] iArr = new int[i];
                if (intArray == null) {
                    intArray = iArr;
                }
                int i2 = bundle.getInt(Integer.toString(2, 36), -1);
                boolean[] booleanArray = bundle.getBooleanArray(Integer.toString(3, 36));
                boolean[] zArr = new boolean[i];
                if (booleanArray == null) {
                    booleanArray = zArr;
                }
                return new tpe(toeVar, intArray, i2, booleanArray);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                int i3 = bundle.getInt(Integer.toString(0, 36), 0);
                long j = bundle.getLong(Integer.toString(1, 36), -9223372036854775807L);
                long j2 = bundle.getLong(Integer.toString(2, 36), 0L);
                boolean z = bundle.getBoolean(Integer.toString(3, 36));
                Bundle bundle3 = bundle.getBundle(Integer.toString(4, 36));
                v8 v8Var = bundle3 != null ? (v8) v8.w0.e(bundle3) : v8.Y;
                pje pjeVar = new pje();
                pjeVar.h(null, null, i3, j, j2, v8Var, z);
                return pjeVar;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                Bundle bundle4 = bundle.getBundle(Integer.toString(1, 36));
                j68 j68Var = bundle4 != null ? (j68) j68.Y.e(bundle4) : null;
                long j3 = bundle.getLong(Integer.toString(2, 36), -9223372036854775807L);
                long j4 = bundle.getLong(Integer.toString(3, 36), -9223372036854775807L);
                long j5 = bundle.getLong(Integer.toString(4, 36), -9223372036854775807L);
                boolean z2 = bundle.getBoolean(Integer.toString(5, 36), false);
                boolean z3 = bundle.getBoolean(Integer.toString(6, 36), false);
                Bundle bundle5 = bundle.getBundle(Integer.toString(7, 36));
                y58 y58Var = bundle5 != null ? new y58(bundle5.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle5.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle5.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle5.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle5.getFloat(Integer.toString(4, 36), -3.4028235E38f)) : null;
                boolean z4 = bundle.getBoolean(Integer.toString(8, 36), false);
                long j6 = bundle.getLong(Integer.toString(9, 36), 0L);
                long j7 = bundle.getLong(Integer.toString(10, 36), -9223372036854775807L);
                int i4 = bundle.getInt(Integer.toString(11, 36), 0);
                int i5 = bundle.getInt(Integer.toString(12, 36), 0);
                long j8 = bundle.getLong(Integer.toString(13, 36), 0L);
                sje sjeVar = new sje();
                sjeVar.b(sje.H0, j68Var, null, j3, j4, j5, z2, z3, y58Var, j6, j7, i4, i5, j8);
                sjeVar.A0 = z4;
                return sjeVar;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                yc5 yc5Var2 = vu5.W0;
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                po5 po5Var2 = ws6.b;
                return new toe(bundle.getString(Integer.toString(1, 36), ""), (vu5[]) ((ns6) mt0.n(yc5Var2, parcelableArrayList2, e8c.X)).toArray(new vu5[0]));
            case 18:
                kce kceVar = toe.X;
                ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                po5 po5Var3 = ws6.b;
                return new voe((toe[]) ((ns6) mt0.n(kceVar, parcelableArrayList3, e8c.X)).toArray(new toe[0]));
            case 20:
                kce kceVar2 = gpe.c;
                ArrayList parcelableArrayList4 = bundle.getParcelableArrayList(Integer.toString(0, 36));
                po5 po5Var4 = ws6.b;
                List listN = mt0.n(kceVar2, parcelableArrayList4, e8c.X);
                jn jnVar = new jn(4);
                for (int i6 = 0; i6 < ((e8c) listN).o; i6++) {
                    gpe gpeVar = (gpe) ((e8c) listN).get(i6);
                    jnVar.I(gpeVar.a, gpeVar);
                }
                return new hpe((j8c) jnVar.k());
            case 21:
                Bundle bundle6 = bundle.getBundle(Integer.toString(0, 36));
                bundle6.getClass();
                yc5 yc5Var3 = vu5.W0;
                ArrayList parcelableArrayList5 = bundle6.getParcelableArrayList(Integer.toString(0, 36));
                po5 po5Var5 = ws6.b;
                toe toeVar2 = new toe(bundle6.getString(Integer.toString(1, 36), ""), (vu5[]) ((ns6) mt0.n(yc5Var3, parcelableArrayList5, e8c.X)).toArray(new vu5[0]));
                int[] intArray2 = bundle.getIntArray(Integer.toString(1, 36));
                return intArray2 == null ? new gpe(toeVar2) : new gpe(toeVar2, xie.f(intArray2));
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return lce.a(((Integer) obj).intValue());
    }
}
