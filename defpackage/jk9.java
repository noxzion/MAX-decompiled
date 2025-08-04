package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.util.Arrays;
import javax.inject.Provider;
import kotlin.NoWhenBranchMatchedException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class jk9 implements jo2, j26, lh6, of3, swe, nbc, aj6, Provider, ufc {
    public static jk9 a;
    public static final jk9 b = new jk9();
    public static final dr0 c = new dr0(new xq0(new wq0(-1303424355, -1722854755, 1716474525), new yq0(new zq0(6907365, 694773221), new ar0(6907365, 1030317541), new br0(6909352, 1382641064)), new cr0(-16745729, 704643071, -16745729, 704643071), -14471622, -3158065, -2133864497, 536870911, 536870911, 704643071, 536870911, 704643071, new int[]{-12894370, -13157810, -13487043}), new gr0(new hr0(-1, -520093697, -1, -520093697), -12542721, -520093697, -520093697, -2046820353, -2130706433, -1, -520093697, -2130706433, -2130706433, -1107296257), new er0(-520093697, -520093697, -13487042, -1191182337, -2130706433, -1543503873, -1543503873, -36771, -2130706433, -1, -855638017, -1543503873, 1895825407, -855638017), new fr0(1728053247, -14078413, 352321535));
    public static final dr0 o = new dr0(new xq0(new wq0(-1722117017, -1722117017, 1717212263), new yq0(new zq0(16777215, 704643071), new ar0(6907365, 1030317541), new br0(6909352, 1382641064)), new cr0(-1, 704643071, -16745729, 704643071), -9869851, -520093697, -2130706433, 704643071, 536870911, 704643071, 704643071, 1040187391, new int[]{-7845452, -9217331, -10655003}), new gr0(new hr0(-10655003, -520093697, -1, -520093697), -520093697, -1191182337, -520093697, -2130706433, -1543503873, -1, -520093697, -2130706433, -2130706433, -520093697), new er0(-520093697, -520093697, -9869851, -520093697, -2130706433, -520093697, -520093697, -36771, -2130706433, -1, -855638017, -1543503873, 1895825407, -855638017), new fr0(-2046820353, -9217331, 452984831));
    public static final j53 X = new j53(new b43(new a43(0, -15461356, -15461356, 1297112007), new c43(-2405632, 721429580, 1305464783, 1946157055, 721429580, 1305464783, -4703924, 721429580, 1305464783, -15166245, 721429580, 1305464783, 721429580, 1305464783, -13290047, 721429580, 1305464783, 721429580, 1305464783, 721429580, 1305464783, -10669092, 721429580, 1305464783), new f43(new d43(452984831, new int[]{16777215, 285212671, 553648127}), new e43(452984831, new int[]{16777215, 285212671, 553648127}), new h43(new g43(704643071, new int[]{16777215, 704643071}), new int[]{872415231, -2130706433}), new j43(new i43(704643071, new int[]{16777215, 704643071}), new int[]{872415231, -2130706433})), -15461356, 1932407608, -868400310, 352321535, -12762294, -12500154, new int[]{-1304740002, -1305332675}, new int[]{-12894370, -13487043}, new int[]{-650625467, -1304936891, -1942471099}, new int[]{-15856111, -15856111}), new w53(-855638017, -855638017), new k53(-16745729), new v53(1882734149, -855638017, 536870911), new z33(-16745729, -5058310, -1579033, -48049, -16745729, -1, 1895825407), new p53(855638016, 637534208, 687865856, 687865856), new s53(new r53(new q53(-16751924)), new t53(1207959551, -1728021761), new u53(1207959551, -1728021761)));
    public static final qme Y = new qme(new pme(-14803164, -1, 352321535, -16745729, 1728053247, 184549375, -1728021761), new tme(-855638017, 1895825407, -15921907, -16745729, -1548240711, -1548240711, -1559425779, 2063597567), new rme(-855638017, 1895825407, -8815492, -11579312, -15921907, -16745729, 352321535, -1548240711, -1548240711, -1548240711, -1548240711, -1559425779, 2063597567, -1728021761, 184549375), new sme(536870911, 268435455));
    public static final avf Z = new avf(new zuf(-14803164, -14803164, -15198184, 401074151), new dvf(-1, -2130706433, -2130706433, -1108875289, 1474815975, -1579033, -16745729), new bvf(-16745729, -855638017, 1895825407, -8815492, 1895825407), new cvf(-16745729, 15198183, 266856423));
    public static final jk9 w0 = new jk9();
    public static final jk9 x0 = new jk9();
    public static final jk9 y0 = new jk9();
    public static final jk9 z0 = new jk9();

    public static final mc6 i() {
        int i = nc6.o;
        mc6 mc6Var = new mc6();
        mc6Var.a = 0;
        mc6Var.b = 0;
        mc6Var.c = 0.0f;
        mc6Var.d = 0;
        mc6Var.e = false;
        mc6Var.f = 1;
        return mc6Var;
    }

    public static final void j(jk9 jk9Var, String str) {
        tn7 tn7Var;
        jk9Var.getClass();
        int iT = hr1.t(2);
        if (iT == 0) {
            tn7Var = tn7.X;
        } else if (iT == 1) {
            tn7Var = tn7.Y;
        } else if (iT == 2) {
            tn7Var = tn7.Z;
        } else {
            if (iT != 3) {
                if (iT != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                return;
            }
            tn7Var = tn7.w0;
        }
        udd.K(tn7Var, "Scout", str, new Object[0]);
    }

    public static String l(short s) {
        return String.format("0x%s", Arrays.copyOf(new Object[]{Integer.toHexString(s & 65535)}, 1));
    }

    public static e51 p(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -2105248304) {
            if (iHashCode != -1881579439) {
                if (iHashCode != -1284823979) {
                    if (iHashCode == 65120 && str.equals("ASR")) {
                        return e51.o;
                    }
                } else if (str.equals("ADD_PARTICIPANT")) {
                    return e51.a;
                }
            } else if (str.equals("RECORD")) {
                return e51.b;
            }
        } else if (str.equals("MOVIE_SHARE")) {
            return e51.c;
        }
        return null;
    }

    public static w2d q(JSONObject jSONObject) {
        return jSONObject.has("roomId") ? new v2d(jSONObject.getInt("roomId")) : u2d.a;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        int i = v2c.g;
        udd.s("v2c", "RECENT ADDED update handle fail", (Throwable) obj);
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        return new ox7(new mm4((nm4) obj, pec.a(0, "SELECT * FROM draft_uploads"), 0));
    }

    @Override // defpackage.aj6
    public kja b() {
        return new yi6(ui6.n, null);
    }

    @Override // defpackage.jo2
    public dr0 c() {
        return c;
    }

    @Override // defpackage.jo2
    public avf d() {
        return Z;
    }

    @Override // defpackage.lh6
    public boolean e() {
        return true;
    }

    @Override // defpackage.jo2
    public dr0 f() {
        return o;
    }

    @Override // defpackage.nbc
    public void g(Object obj) {
        try {
            g13.a((Closeable) obj);
        } catch (IOException unused) {
        }
    }

    @Override // javax.inject.Provider
    public Object get() {
        return j90.f;
    }

    @Override // defpackage.lh6
    public long h() {
        return System.currentTimeMillis();
    }

    @Override // defpackage.jo2
    public qme k() {
        return Y;
    }

    @Override // defpackage.aj6
    public kja m(ui6 ui6Var, mi6 mi6Var) {
        return new yi6(ui6Var, mi6Var);
    }

    @Override // defpackage.lh6
    public boolean n(long j) {
        return System.currentTimeMillis() < j;
    }

    @Override // defpackage.jo2
    public j53 o() {
        return X;
    }
}
