package defpackage;

import android.graphics.drawable.Drawable;
import java.util.List;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.messages.settings.MessagesSettingsScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class be8 implements nf3, le8, e26, of3, j26, otc, so6, to6, j75, k75 {
    public final /* synthetic */ int a;

    public /* synthetic */ be8(int i) {
        this.a = i;
    }

    @Override // defpackage.j75
    public d75[] a() {
        return new d75[]{new p79()};
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                ((qza) obj).prepare();
                break;
            case 1:
                ((qza) obj).E();
                break;
            case 3:
                ((qza) obj).v();
                break;
            case 10:
                Drawable drawable = mn8.Z0;
                udd.s("mn8", "Can't save file", (Throwable) obj);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                p10 p10Var = (p10) obj;
                for (int i = 0; i < p10Var.b(); i++) {
                    m00 m00VarJ = p10Var.d(i).j();
                    m00VarJ.i = g10.a;
                    m00VarJ.k = 0.0f;
                    p10Var.e(i, m00VarJ.a());
                }
                break;
            case 13:
                udd.s("to8", "cancelUploadAttachAcync: failed", (Throwable) obj);
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                m00 m00Var = (m00) obj;
                m00Var.k = 0.0f;
                m00Var.o = 0L;
                m00Var.p = 0L;
                break;
            case 28:
                ((m00) obj).i = g10.c;
                break;
            default:
                udd.r("fd9", "Can't hide controls");
                break;
        }
    }

    @Override // defpackage.e26, defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 7:
                return Long.valueOf(((xw3) obj).b);
            case 8:
                return Long.valueOf(((xw3) obj).c);
            case 9:
                return ws6.j(jjd.S(new kce(19), ((s88) obj).p().b));
            case 10:
            case Protos.Attaches.Attach.PRESENT /* 12 */:
            case 13:
            case Protos.Attaches.Attach.LOCATION /* 14 */:
            case 21:
            case 22:
            case 23:
            default:
                return (noe) obj;
            case 11:
                return String.valueOf((Long) obj);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                et8 et8Var = (et8) obj;
                et8Var.getClass();
                return new ox7(new dt8(et8Var, pec.a(0, "SELECT * FROM message_uploads"), 0));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return r1g.u((at8) obj);
            case LangUtils.HASH_SEED /* 17 */:
                List list = (List) obj;
                return list.isEmpty() ? hx7.a : ax7.e(list);
            case 18:
                List list2 = (List) obj;
                return list2.isEmpty() ? hx7.a : ax7.e(list2);
            case 19:
                et8 et8Var2 = (et8) obj;
                et8Var2.getClass();
                return new y63(2, new g74(7, et8Var2));
            case 20:
                return ((OneMeRoomDatabase) obj).E();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return (moe) obj;
        }
    }

    @Override // defpackage.so6, defpackage.to6
    public boolean c(int i, int i2, int i3, int i4, int i5) {
        switch (this.a) {
            case 22:
                if ((i2 != 67 || i3 != 79 || i4 != 77 || (i5 != 77 && i != 2)) && (i2 != 77 || i3 != 76 || i4 != 76 || (i5 != 84 && i != 2))) {
                }
                break;
            default:
                if ((i2 != 67 || i3 != 79 || i4 != 77 || (i5 != 77 && i != 2)) && (i2 != 77 || i3 != 76 || i4 != 76 || (i5 != 84 && i != 2))) {
                }
                break;
        }
        return false;
    }

    public void e(qza qzaVar, jc8 jc8Var) {
        am7.B(qzaVar, jc8Var);
    }

    @Override // defpackage.le8
    public Object h(cd8 cd8Var, ic8 ic8Var, int i) {
        switch (this.a) {
            case 2:
                hr1.r(cd8Var);
                throw null;
            case 3:
            default:
                cd8Var.s(ic8Var);
                cd8Var.e.getClass();
                return swb.A(new p2d(-6));
            case 4:
                hr1.r(cd8Var);
                throw null;
        }
    }

    @Override // defpackage.otc
    public int i(int i) {
        k77[] k77VarArr = MessagesSettingsScreen.Y;
        return 4;
    }

    @Override // defpackage.k75
    /* renamed from: a */
    public e75[] mo0a() {
        return new e75[]{new q79(16, s1e.W)};
    }
}
