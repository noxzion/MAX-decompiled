package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class f00 implements of3, v1b, j26, nf3, vic {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;

    public /* synthetic */ f00() {
        this.a = 19;
        this.b = 0L;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        long j = this.b;
        switch (this.a) {
            case 0:
                urd.O((m00) obj, g10.o, j);
                break;
            case 1:
                y52 y52Var = (y52) obj;
                y52Var.L = j;
                y52Var.M = false;
                break;
            case 2:
                y52 y52Var2 = (y52) obj;
                f62 f62Var = y52Var2.p;
                if (f62Var == null) {
                    f62Var = f62.h;
                }
                e62 e62VarA = f62Var.a();
                e62VarA.a = j;
                y52Var2.p = new f62(e62VarA);
                break;
            case 3:
                y52 y52Var3 = (y52) obj;
                f62 f62Var2 = y52Var3.p;
                if (f62Var2 == null) {
                    f62Var2 = f62.h;
                }
                e62 e62VarA2 = f62Var2.a();
                e62VarA2.e = j;
                y52Var3.p = new f62(e62VarA2);
                break;
            case 4:
                ((y52) obj).x = j;
                break;
            case 5:
                y52 y52Var4 = (y52) obj;
                if (y52Var4.Y < j || j == 0) {
                    y52Var4.Y = j;
                    break;
                }
                break;
            case 6:
                y52 y52Var5 = (y52) obj;
                i62 i62Var = y52Var5.n;
                md4 md4Var = md4.REGULAR;
                ArrayList arrayListN = oyb.n(i62Var, j, md4Var);
                y52Var5.n.d(md4Var).clear();
                i62.e(md4Var);
                y52Var5.n.d(md4Var).addAll(arrayListN);
                i62.e(md4Var);
                y52Var5.Z = 0L;
                b62 b62Var = b62.f;
                y52Var5.q = b62Var;
                y52Var5.r = b62Var;
                y52Var5.s = b62Var;
                y52Var5.t = b62Var;
                y52Var5.u = b62Var;
                y52Var5.v = b62Var;
                y52Var5.w = b62Var;
                n62 n62Var = y52Var5.b;
                if (n62Var == n62.b || (n62Var == n62.a && j == y52Var5.k)) {
                    y52Var5.j = 0L;
                    y52Var5.m = 0;
                    y52Var5.q = null;
                    y52Var5.r = null;
                    y52Var5.u = null;
                    y52Var5.t = null;
                    y52Var5.s = null;
                    y52Var5.v = null;
                    y52Var5.w = null;
                    break;
                }
                break;
            case 7:
                ((y52) obj).f = j;
                break;
            case 8:
                y52 y52Var6 = (y52) obj;
                f62 f62Var3 = y52Var6.p;
                if (f62Var3 == null) {
                    f62Var3 = f62.h;
                }
                e62 e62VarA3 = f62Var3.a();
                e62VarA3.d = j;
                y52Var6.p = new f62(e62VarA3);
                break;
            case 9:
                y52 y52Var7 = (y52) obj;
                if (y52Var7.Z < j) {
                    y52Var7.Z = j;
                    break;
                }
                break;
            case 10:
            case Protos.Attaches.Attach.LOCATION /* 14 */:
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
            case 20:
            case 21:
            default:
                Locale locale = Locale.ENGLISH;
                udd.s("be9", "Can't load track for message " + j, (Throwable) obj);
                break;
            case 11:
                ((gi3) obj).t = j;
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                gi3 gi3Var = (gi3) obj;
                gi3Var.j = 2;
                gi3Var.s = j;
                break;
            case 13:
                ((gi3) obj).r = j;
                break;
            case LangUtils.HASH_SEED /* 17 */:
                Locale locale2 = Locale.ENGLISH;
                udd.s("l95", "loadFromMarker: failed to load from marker=" + j, (Throwable) obj);
                break;
            case 18:
                Locale locale3 = Locale.ENGLISH;
                udd.s("w95", "assetsUpdate: failed request, sync=" + j, (Throwable) obj);
                break;
            case 19:
                Locale locale4 = Locale.ENGLISH;
                udd.s("aa5", "assetsUpdate: failed request, sync=" + j, (Throwable) obj);
                break;
            case 22:
                Locale locale5 = Locale.ENGLISH;
                udd.s("fa5", "loadFromMarker: failed to load from marker=" + j, (Throwable) obj);
                break;
            case 23:
                ((qza) obj).seekTo(j);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new w63(((p95) obj).a(), 2, new u85(3, this.b, true));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                List list = (List) obj;
                return list.isEmpty() ? dhd.g(Boolean.FALSE) : new rs9(new lx7(dhd.g(list), new dd9(3), 3), new f00(this.b, 16));
            case 20:
                List list2 = (List) obj;
                return list2.isEmpty() ? dhd.g(Boolean.FALSE) : new rs9(new lx7(dhd.g(list2), new dd9(3), 3), new f00(this.b, 21));
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                et8 et8Var = (et8) obj;
                et8Var.getClass();
                pec pecVarA = pec.a(1, "SELECT * FROM message_uploads WHERE message_id = ?");
                pecVarA.j(1, this.b);
                return new ox7(new dt8(et8Var, pecVarA, 1));
            case 26:
                Cursor cursor = (Cursor) obj;
                cursor.moveToNext();
                return new jje(cursor.getLong(0), this.b);
            default:
                yxe yxeVar = (yxe) obj;
                yxeVar.getClass();
                return new y63(2, new ma5(yxeVar, this.b, 4));
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        switch (this.a) {
            case 10:
                if (((p89) ((zde) obj).f).Z == this.b) {
                }
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                if (((xtd) obj).a == this.b) {
                }
                break;
            case 21:
                if (((osd) obj).a == this.b) {
                }
                break;
            case 27:
                prc prcVar = (prc) obj;
                i22 i22Var = prcVar.o;
                if (i22Var == null || !i22Var.J() || prcVar.o.k().n() != this.b) {
                }
                break;
            default:
                if (((qxe) obj).b == this.b) {
                }
                break;
        }
        return false;
    }

    public /* synthetic */ f00(long j, int i) {
        this.a = i;
        this.b = j;
    }
}
