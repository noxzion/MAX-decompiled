package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class xsd implements of3, j26, lk0, v1b, z77 {
    public final /* synthetic */ int a;

    public /* synthetic */ xsd(int i) {
        this.a = i;
    }

    @Override // defpackage.lk0
    public void accept(Object obj, Object obj2) {
        switch (this.a) {
            case 3:
                ((List) obj).addAll((List) obj2);
                break;
            default:
                ((ArrayList) obj).addAll((List) obj2);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        hx7 hx7Var = hx7.a;
        switch (this.a) {
            case 1:
                return (osd) ((Map.Entry) obj).getValue();
            case 2:
            case 3:
            case 4:
            case 7:
            case 8:
            case 10:
            case 11:
            case Protos.Attaches.Attach.PRESENT /* 12 */:
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
            default:
                bud budVar = (bud) obj;
                cud cudVar = new cud();
                cudVar.a = budVar.a;
                cudVar.b = budVar.b;
                cudVar.c = budVar.c;
                cudVar.d = budVar.d;
                cudVar.e = budVar.e;
                cudVar.f = budVar.f;
                cudVar.g = budVar.g;
                cudVar.h = budVar.h;
                cudVar.i = budVar.i;
                return cudVar;
            case 5:
                return ((ht) obj).c;
            case 6:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((List) obj).iterator();
                while (it.hasNext()) {
                    arrayList.add(fu7.r((psd) it.next()));
                }
                return arrayList;
            case 9:
                return Long.valueOf(((utd) obj).c);
            case 13:
                return ((atd) obj).c;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return fu7.r((psd) obj);
            case LangUtils.HASH_SEED /* 17 */:
                return ((ht) obj).o;
            case 18:
                List list = (List) obj;
                return list.isEmpty() ? hx7Var : ax7.e((bud) list.get(0));
            case 19:
                return Long.valueOf(((xtd) obj).a);
            case 20:
                mud mudVar = (mud) obj;
                mudVar.getClass();
                return new y63(2, new g74(13, mudVar));
            case 21:
                List list2 = (List) obj;
                return list2.isEmpty() ? hx7Var : ax7.e((bud) list2.get(0));
            case 22:
                cud cudVar2 = (cud) obj;
                long j = cudVar2.a;
                vtd vtdVar = new vtd();
                vtdVar.a = j;
                vtdVar.b = cudVar2.b;
                vtdVar.c = cudVar2.c;
                vtdVar.d = cudVar2.d;
                vtdVar.e = cudVar2.e;
                vtdVar.f = cudVar2.f;
                vtdVar.g = cudVar2.g;
                vtdVar.h = cudVar2.h;
                vtdVar.i = cudVar2.i;
                return new bud(vtdVar);
            case 23:
                List list3 = (List) obj;
                return list3.isEmpty() ? hx7Var : ax7.e(list3);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return ((OneMeRoomDatabase) obj).Q();
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        switch (this.a) {
            case 8:
                if (((f2c) obj).a == r2c.STICKER) {
                }
                break;
            default:
                if (((ioa) obj).Y != 0) {
                }
                break;
        }
        return false;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        Throwable th = (Throwable) obj;
        switch (this.a) {
            case 0:
                udd.s("zsd", "putSticker: failed", th);
                break;
            case 2:
                udd.s("zsd", "storeSections: failed", th);
                break;
            case 7:
                udd.s("zsd", "onStickersLoadedFromNetwork: write to stickers db failed", th);
                break;
            case 10:
                udd.s("zsd", "Can't update recents", th);
                break;
            case 11:
                udd.s("zsd", "load: failed", th);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                udd.s("zsd", "clear: failed to clear repository", th);
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                udd.s("btd", "createSticker: failed", th);
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                udd.s("lud", "clear: repository clear failed", th);
                break;
            case 27:
                udd.s("k3e", "Got error during handling event", th);
                break;
            default:
                udd.s("k3e", "loadBotCommands: exception", th);
                break;
        }
    }
}
