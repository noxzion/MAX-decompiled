package defpackage;

import android.content.Context;
import android.view.View;
import java.util.Map;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.messages.list.loader.MessageModel;
import one.me.sdk.messagewrite.MessageWriteWidget;
import one.me.sdk.richvector.EnhancedAnimatedVectorDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class xz6 implements u16 {
    public final /* synthetic */ int a;

    public /* synthetic */ xz6(int i) {
        this.a = i;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        String str;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(p0e.Q((String) ((Map.Entry) obj).getKey(), "MP4", false));
            case 1:
                return new wb5(3, (String) ((Map.Entry) obj).getValue());
            case 2:
                return Boolean.valueOf(p0e.Q((String) ((Map.Entry) obj).getKey(), "MP4", false));
            case 3:
                Map.Entry entry = (Map.Entry) obj;
                return new vb5(3, -1, am7.q((String) entry.getKey()), 0, (String) entry.getValue());
            case 4:
                uae uaeVar = ((TamErrorException) obj).a;
                r17.E0.getClass();
                if (uaeVar instanceof lae) {
                    String str2 = ((lae) uaeVar).b;
                    return (hhd.f(str2, "service.unavailable") || hhd.f(str2, "service.timeout")) ? new c17(new hge(rhc.Q), new hge(rhc.P)) : new c17(new hge(rhc.O), new hge(rhc.N));
                }
                String str3 = uaeVar.b;
                if (hhd.f(str3, "contact.not.found") || hhd.f(str3, "not.found")) {
                    return d17.a;
                }
                if (hhd.f(str3, "too.many.requests")) {
                    return e17.a;
                }
                String str4 = uaeVar.o;
                return new b17((str4 == null || str4.length() == 0) ? new hge(cic.E) : new lge(str4));
            case 5:
                return ((yk7) obj).b;
            case 6:
                ln7 ln7Var = (ln7) obj;
                String str5 = ln7Var.d;
                return new on7(1, 0L, ln7Var, hhd.f(str5, "COLD_START") || hhd.f(str5, "WARM_START"));
            case 7:
                return obj.toString();
            case 8:
                return Long.toString(((Long) obj).longValue());
            case 9:
                return jue.a;
            case 10:
                return new EnhancedAnimatedVectorDrawable((Context) obj, j6a.b);
            case 11:
                return new EnhancedAnimatedVectorDrawable((Context) obj, j6a.d);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return Long.valueOf(((ei8) obj).a);
            case 13:
                tf3 tf3Var = (tf3) obj;
                if (!tf3Var.Y && !e07.A(tf3Var) && tf3Var.k() == 0 && (!tf3Var.t() || !tf3Var.v())) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return ((ira) obj).c.toString();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return ((ira) obj).c.toString();
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return Boolean.valueOf(((View) obj).isClickable());
            case LangUtils.HASH_SEED /* 17 */:
                return new a1f(0, ((pda) obj).getIcon().a.c);
            case 18:
                return new yq8((Context) obj);
            case 19:
                return Boolean.valueOf(((xr8) obj).a.a == zyb.c);
            case 20:
                k77[] k77VarArr = MessageWriteWidget.J0;
                return new a1f(0, ((pda) obj).getIcon().a.c);
            case 21:
                return Boolean.valueOf(((uv6) obj).b instanceof MessageModel);
            case 22:
                return Boolean.valueOf(((zm8) obj) == zm8.Z);
            case 23:
                hr8 hr8Var = (hr8) obj;
                return new or9(hr8Var.c, hr8Var.e, hr8Var.i, ep4.MESSAGES_LIMIT);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                hr8 hr8Var2 = (hr8) obj;
                return new or9(hr8Var2.c, hr8Var2.e, hr8Var2.i, ep4.NOTIFICATIONS_LIMIT);
            case 25:
                return Boolean.valueOf(((si2) obj).f.isEmpty());
            case 26:
                return ((hr8) obj).l;
            case 27:
                wo9 wo9Var = (wo9) obj;
                return Boolean.valueOf((!wo9Var.b || (str = wo9Var.a) == null || str.length() == 0) ? false : true);
            case 28:
                return ((tr8) obj).b.b;
            default:
                return Boolean.valueOf(((un3) obj).a == 5);
        }
    }
}
