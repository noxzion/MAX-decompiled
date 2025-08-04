package defpackage;

import android.os.Looper;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class j67 implements h67, of3, v1b, j26, zq7, mk0, d38, e38, lh7, y48 {
    public final /* synthetic */ int a;

    public /* synthetic */ j67(int i) {
        this.a = i;
    }

    @Override // defpackage.d38, defpackage.e38
    public int a(Object obj) {
        switch (this.a) {
            case 19:
                String str = ((o28) obj).a;
                if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
                    return 1;
                }
                return (mze.a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            case 20:
                String str2 = ((p28) obj).a;
                if (str2.startsWith("OMX.google") || str2.startsWith("c2.android")) {
                    return 1;
                }
                return (oze.a >= 26 || !str2.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
            case 21:
                return ((o28) obj).a.startsWith("OMX.google") ? 1 : 0;
            default:
                return ((p28) obj).a.startsWith("OMX.google") ? 1 : 0;
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.a) {
            case 1:
                udd.s("kk7", "Can't load frames", th);
                break;
            default:
                udd.s("vs7", "Got error on chat invalidation", th);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 3:
                return obj.toString();
            case 4:
            case 5:
            default:
                List<yib> list = (List) obj;
                ts7 ts7Var = ts7.b;
                ArrayList arrayList = new ArrayList(list.size());
                for (yib yibVar : list) {
                    try {
                        arrayList.add(new prc(5, null, yibVar.b, null, null, null, 0L, yibVar));
                    } catch (Throwable th) {
                        throw new RuntimeException(th);
                    }
                }
                return new us7(ts7Var, arrayList);
            case 6:
                return ((xib) obj).c;
            case 7:
                udd.s("vs7", "searchChatsAndMessage: search server messages exception", (Throwable) obj);
                return Collections.emptyList();
            case 8:
                udd.s("vs7", "searchChatsAndMessage: search server messages exception", (Throwable) obj);
                return Collections.emptyList();
            case 9:
                return new us7(ts7.c, (List) obj);
            case 10:
                udd.s("vs7", "searchChatsAndMessage: search local chats exception", (Throwable) obj);
                return Collections.emptyList();
            case 11:
                return new us7(ts7.a, (List) obj);
        }
    }

    public Object b() {
        switch (this.a) {
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new dv7();
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new su1();
            case LangUtils.HASH_SEED /* 17 */:
                return new c0b();
            default:
                return new ny2();
        }
    }

    @Override // defpackage.y48
    public void c(o48 o48Var) {
        switch (this.a) {
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                if (o48Var.isConnected()) {
                    r38 r38Var = o48Var.a;
                    r38Var.getClass();
                    oyb.k(Looper.myLooper() == r38Var.X.getLooper());
                    r38Var.o.getClass();
                    return;
                }
                return;
            case 25:
                wn6.o(o48Var);
                throw null;
            case 26:
                o48Var.h.f(26, new i74(21));
                return;
            case 27:
                r38 r38Var2 = o48Var.a;
                Objects.requireNonNull(r38Var2);
                r38Var2.G(new eq6(6, r38Var2));
                return;
            case 28:
                wn6.o(o48Var);
                throw null;
            default:
                if (o48Var.isConnected()) {
                    r38 r38Var3 = o48Var.a;
                    r38Var3.getClass();
                    oyb.k(Looper.myLooper() == r38Var3.X.getLooper());
                    r38Var3.o.getClass();
                    return;
                }
                return;
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        ((hya) obj).h(1);
    }

    @Override // defpackage.h67
    public Object parse(m67 m67Var) {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(m67Var.a0());
            default:
                dp7 dp7Var = new dp7();
                m67Var.s();
                while (m67Var.hasNext()) {
                    String strT = m67Var.T();
                    strT.getClass();
                    switch (strT) {
                        case "auth_token":
                            dp7Var.d = m67Var.H();
                            break;
                        case "session_key":
                            dp7Var.b = m67Var.H();
                            break;
                        case "uid":
                            dp7Var.a = m67Var.H();
                            break;
                        case "session_secret_key":
                            dp7Var.c = m67Var.H();
                            break;
                        case "auth_hash":
                            dp7Var.f = m67Var.H();
                            break;
                        case "api_server":
                            dp7Var.e = m67Var.H();
                            break;
                        default:
                            m67Var.z();
                            break;
                    }
                }
                m67Var.q();
                return dp7Var;
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return !((Locale) obj).getLanguage().equals(Locale.ENGLISH.getLanguage());
    }

    @Override // defpackage.mk0
    public Object apply(Object obj, Object obj2) {
        ss7 ss7Var = (ss7) obj;
        us7 us7Var = (us7) obj2;
        ts7 ts7Var = us7Var.b;
        List list = us7Var.c;
        synchronized (ss7Var) {
            ss7Var.a.add(ts7Var);
            ArrayList arrayList = new ArrayList(ss7Var.b);
            arrayList.addAll(gsc.c(arrayList, list));
            arrayList.sort(new xb4(8));
            ss7Var.b = arrayList;
        }
        return ss7Var;
    }
}
