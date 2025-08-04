package defpackage;

import android.content.Context;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class y7b implements wy6 {
    public final /* synthetic */ int a;

    public /* synthetic */ y7b(int i) {
        this.a = i;
    }

    @Override // defpackage.wy6
    public final Object a(w4 w4Var) {
        switch (this.a) {
            case 0:
                return ((kb5) ((jb5) w4Var.c(jb5.class))).s() ? new eeb(w4Var.d(o2b.class), w4Var.d(s2b.class), w4Var.d(ap3.class), w4Var.d(jb5.class)) : new x6b(w4Var.d(o2b.class), w4Var.d(s2b.class), w4Var.d(jb5.class));
            case 1:
                return (pp7) w4Var.c(kq9.class);
            case 2:
                return (pp7) w4Var.c(voa.class);
            case 3:
                return (pp7) w4Var.c(hjb.class);
            case 4:
                return (pp7) w4Var.c(dq9.class);
            case 5:
                return (pp7) w4Var.c(x19.class);
            case 6:
                return (pp7) w4Var.c(xp9.class);
            case 7:
                return (pp7) w4Var.c(na5.class);
            case 8:
                return (pp7) w4Var.c(eb5.class);
            case 9:
                return (pp7) w4Var.c(ur9.class);
            case 10:
                return (pp7) w4Var.c(e74.class);
            case 11:
                return new b0a(w4Var, 1);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return (pp7) w4Var.c(rp1.class);
            case 13:
                return (pp7) w4Var.c(in7.class);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return (pp7) w4Var.c(o2b.class);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return (pp7) w4Var.c(aw2.class);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return (pp7) w4Var.c(r59.class);
            case LangUtils.HASH_SEED /* 17 */:
                return (pp7) w4Var.c(yk9.class);
            case 18:
                return (pp7) w4Var.c(lud.class);
            case 19:
                return (pp7) w4Var.c(l95.class);
            case 20:
                return (pp7) w4Var.c(v72.class);
            case 21:
                return ((OneMeRoomDatabase) ((c9a) w4Var.c(c9a.class)).m()).V();
            case 22:
                return new of6((mtf) w4Var.c(mtf.class));
            case 23:
                return new vp9((mtf) w4Var.c(mtf.class));
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new s76((pk) w4Var.c(pk.class), (tt0) w4Var.c(tt0.class), (t52) w4Var.c(t52.class));
            case 25:
                return new tve(w4Var.d(pk.class), w4Var.d(ip.class), w4Var.d(f03.class), w4Var.d(xzc.class), w4Var.d(b27.class), w4Var.d(oa3.class));
            case 26:
                return new lve(w4Var.d(pk.class), w4Var.d(ip.class), w4Var.d(pae.class));
            case 27:
                return new i5a((Context) w4Var.c(Context.class), (w6a) w4Var.c(w6a.class));
            case 28:
                return new t7d(0);
            default:
                return h8d.a;
        }
    }
}
