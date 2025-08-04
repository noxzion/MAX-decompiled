package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.os.Looper;
import java.util.List;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class x48 implements y48, kt0, e26, bd8, le8, nf3, ke8 {
    public final /* synthetic */ int a;

    public /* synthetic */ x48(int i) {
        this.a = i;
    }

    @Override // defpackage.bd8
    public void a(hc8 hc8Var, int i) {
        switch (this.a) {
            case 8:
                hc8Var.getClass();
                break;
            case 9:
                hc8Var.getClass();
                break;
            default:
                hc8Var.b(i);
                break;
        }
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        qza qzaVar = (qza) obj;
        switch (this.a) {
            case 13:
                qzaVar.pause();
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                qzaVar.f0();
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                qzaVar.D0();
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                qzaVar.L0();
                break;
            case LangUtils.HASH_SEED /* 17 */:
            case 20:
            case 23:
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
            default:
                qzaVar.stop();
                break;
            case 18:
                qzaVar.V();
                break;
            case 19:
                qzaVar.D();
                break;
            case 21:
                qzaVar.K0();
                break;
            case 22:
                qzaVar.J0();
                break;
            case 25:
                qzaVar.J();
                break;
        }
    }

    @Override // defpackage.e26, defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 4:
                izd izdVar = (izd) obj;
                izdVar.getClass();
                Bundle bundle = new Bundle();
                int i = izdVar.a;
                if (i != 0) {
                    bundle.putInt(izd.o, i);
                }
                int i2 = izdVar.b;
                if (i2 != 0) {
                    bundle.putInt(izd.X, i2);
                }
                int i3 = izdVar.c;
                if (i3 != 0) {
                    bundle.putInt(izd.Y, i3);
                }
                return bundle;
            case 5:
                h68 h68Var = (h68) obj;
                h68Var.getClass();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable(h68.h, h68Var.a);
                String str = h68Var.b;
                if (str != null) {
                    bundle2.putString(h68.i, str);
                }
                String str2 = h68Var.c;
                if (str2 != null) {
                    bundle2.putString(h68.j, str2);
                }
                int i4 = h68Var.d;
                if (i4 != 0) {
                    bundle2.putInt(h68.k, i4);
                }
                int i5 = h68Var.e;
                if (i5 != 0) {
                    bundle2.putInt(h68.l, i5);
                }
                String str3 = h68Var.f;
                if (str3 != null) {
                    bundle2.putString(h68.m, str3);
                }
                String str4 = h68Var.g;
                if (str4 != null) {
                    bundle2.putString(h68.n, str4);
                }
                return bundle2;
            default:
                Bundle bundle3 = (Bundle) obj;
                Uri uri = (Uri) bundle3.getParcelable(h68.h);
                uri.getClass();
                String string = bundle3.getString(h68.i);
                String string2 = bundle3.getString(h68.j);
                int i6 = bundle3.getInt(h68.k, 0);
                int i7 = bundle3.getInt(h68.l, 0);
                String string3 = bundle3.getString(h68.m);
                String string4 = bundle3.getString(h68.n);
                g68 g68Var = new g68();
                g68Var.a = uri;
                g68Var.b = c49.l(string);
                g68Var.c = string2;
                g68Var.d = i6;
                g68Var.e = i7;
                g68Var.f = string3;
                g68Var.g = string4;
                return new h68(g68Var);
        }
    }

    @Override // defpackage.ke8
    public void b(qza qzaVar, ic8 ic8Var, List list) {
        switch (this.a) {
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                qzaVar.w0(list);
                break;
            default:
                qzaVar.w0(list);
                break;
        }
    }

    @Override // defpackage.y48
    public void c(o48 o48Var) {
        if (o48Var.isConnected()) {
            r38 r38Var = o48Var.a;
            r38Var.getClass();
            oyb.k(Looper.myLooper() == r38Var.X.getLooper());
            r38Var.o.getClass();
        }
    }

    @Override // defpackage.kt0
    public lt0 e(Bundle bundle) {
        Bundle bundle2;
        Bundle bundle3;
        switch (this.a) {
            case 1:
                String string = bundle.getString(Integer.toString(0, 36), "");
                string.getClass();
                Bundle bundle4 = bundle.getBundle(Integer.toString(1, 36));
                y58 y58Var = bundle4 == null ? y58.Y : new y58(bundle4.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle4.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle4.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle4.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle4.getFloat(Integer.toString(4, 36), -3.4028235E38f));
                Bundle bundle5 = bundle.getBundle(Integer.toString(2, 36));
                y78 y78Var = bundle5 == null ? y78.W0 : (y78) y78.X0.e(bundle5);
                Bundle bundle6 = bundle.getBundle(Integer.toString(3, 36));
                return new j68(string, bundle6 == null ? u58.Z : (u58) s58.Y.e(bundle6), null, y58Var, y78Var);
            case 2:
                r58 r58Var = new r58();
                long j = bundle.getLong(Integer.toString(0, 36), 0L);
                boolean z = true;
                swb.e(j >= 0);
                r58Var.a = j;
                long j2 = bundle.getLong(Integer.toString(1, 36), Long.MIN_VALUE);
                if (j2 != Long.MIN_VALUE && j2 < 0) {
                    z = false;
                }
                swb.e(z);
                r58Var.b = j2;
                r58Var.c = bundle.getBoolean(Integer.toString(2, 36), false);
                r58Var.d = bundle.getBoolean(Integer.toString(3, 36), false);
                r58Var.e = bundle.getBoolean(Integer.toString(4, 36), false);
                return new u58(r58Var);
            case 3:
                return new y58(bundle.getLong(Integer.toString(0, 36), -9223372036854775807L), bundle.getLong(Integer.toString(1, 36), -9223372036854775807L), bundle.getLong(Integer.toString(2, 36), -9223372036854775807L), bundle.getFloat(Integer.toString(3, 36), -3.4028235E38f), bundle.getFloat(Integer.toString(4, 36), -3.4028235E38f));
            default:
                w78 w78Var = new w78();
                w78Var.a = bundle.getCharSequence(Integer.toString(0, 36));
                w78Var.b = bundle.getCharSequence(Integer.toString(1, 36));
                w78Var.c = bundle.getCharSequence(Integer.toString(2, 36));
                w78Var.d = bundle.getCharSequence(Integer.toString(3, 36));
                w78Var.e = bundle.getCharSequence(Integer.toString(4, 36));
                w78Var.f = bundle.getCharSequence(Integer.toString(5, 36));
                w78Var.g = bundle.getCharSequence(Integer.toString(6, 36));
                w78Var.h = (Uri) bundle.getParcelable(Integer.toString(7, 36));
                byte[] byteArray = bundle.getByteArray(Integer.toString(10, 36));
                Integer numValueOf = bundle.containsKey(Integer.toString(29, 36)) ? Integer.valueOf(bundle.getInt(Integer.toString(29, 36))) : null;
                w78Var.k = byteArray != null ? (byte[]) byteArray.clone() : null;
                w78Var.l = numValueOf;
                w78Var.m = (Uri) bundle.getParcelable(Integer.toString(11, 36));
                w78Var.x = bundle.getCharSequence(Integer.toString(22, 36));
                w78Var.y = bundle.getCharSequence(Integer.toString(23, 36));
                w78Var.z = bundle.getCharSequence(Integer.toString(24, 36));
                w78Var.C = bundle.getCharSequence(Integer.toString(27, 36));
                w78Var.D = bundle.getCharSequence(Integer.toString(28, 36));
                w78Var.E = bundle.getCharSequence(Integer.toString(30, 36));
                w78Var.F = bundle.getBundle(Integer.toString(1000, 36));
                boolean zContainsKey = bundle.containsKey(Integer.toString(8, 36));
                lpa lpaVar = zxb.a;
                if (zContainsKey && (bundle3 = bundle.getBundle(Integer.toString(8, 36))) != null) {
                    w78Var.i = (zxb) lpaVar.e(bundle3);
                }
                if (bundle.containsKey(Integer.toString(9, 36)) && (bundle2 = bundle.getBundle(Integer.toString(9, 36))) != null) {
                    w78Var.j = (zxb) lpaVar.e(bundle2);
                }
                if (bundle.containsKey(Integer.toString(12, 36))) {
                    w78Var.n = Integer.valueOf(bundle.getInt(Integer.toString(12, 36)));
                }
                if (bundle.containsKey(Integer.toString(13, 36))) {
                    w78Var.o = Integer.valueOf(bundle.getInt(Integer.toString(13, 36)));
                }
                if (bundle.containsKey(Integer.toString(14, 36))) {
                    w78Var.p = Integer.valueOf(bundle.getInt(Integer.toString(14, 36)));
                }
                if (bundle.containsKey(Integer.toString(15, 36))) {
                    w78Var.q = Boolean.valueOf(bundle.getBoolean(Integer.toString(15, 36)));
                }
                if (bundle.containsKey(Integer.toString(16, 36))) {
                    w78Var.r = Integer.valueOf(bundle.getInt(Integer.toString(16, 36)));
                }
                if (bundle.containsKey(Integer.toString(17, 36))) {
                    w78Var.s = Integer.valueOf(bundle.getInt(Integer.toString(17, 36)));
                }
                if (bundle.containsKey(Integer.toString(18, 36))) {
                    w78Var.t = Integer.valueOf(bundle.getInt(Integer.toString(18, 36)));
                }
                if (bundle.containsKey(Integer.toString(19, 36))) {
                    w78Var.u = Integer.valueOf(bundle.getInt(Integer.toString(19, 36)));
                }
                if (bundle.containsKey(Integer.toString(20, 36))) {
                    w78Var.v = Integer.valueOf(bundle.getInt(Integer.toString(20, 36)));
                }
                if (bundle.containsKey(Integer.toString(21, 36))) {
                    w78Var.w = Integer.valueOf(bundle.getInt(Integer.toString(21, 36)));
                }
                if (bundle.containsKey(Integer.toString(25, 36))) {
                    w78Var.A = Integer.valueOf(bundle.getInt(Integer.toString(25, 36)));
                }
                if (bundle.containsKey(Integer.toString(26, 36))) {
                    w78Var.B = Integer.valueOf(bundle.getInt(Integer.toString(26, 36)));
                }
                return new y78(w78Var);
        }
    }

    @Override // defpackage.le8
    public Object h(cd8 cd8Var, ic8 ic8Var, int i) {
        switch (this.a) {
            case 11:
                hr1.r(cd8Var);
                throw null;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                hr1.r(cd8Var);
                throw null;
            case LangUtils.HASH_SEED /* 17 */:
                return cd8Var.m(ic8Var);
            case 20:
                hr1.r(cd8Var);
                throw null;
            case 23:
                cd8Var.s(ic8Var);
                cd8Var.e.getClass();
                return swb.A(new p2d(-6));
            case 27:
                hr1.r(cd8Var);
                throw null;
            default:
                hr1.r(cd8Var);
                throw null;
        }
    }

    public /* synthetic */ x48(Object obj, int i, Object obj2) {
        this.a = i;
    }
}
