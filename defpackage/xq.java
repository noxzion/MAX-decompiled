package defpackage;

import android.content.Context;
import android.hardware.SensorManager;
import android.os.PowerManager;
import java.io.File;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class xq implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ t97 b;

    public /* synthetic */ xq() {
        this.a = 23;
        this.b = mqc.l;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        Object next;
        switch (this.a) {
            case 0:
                return new aj7(this.b);
            case 1:
                return n1g.a(((n3a) ((pae) this.b.getValue())).e());
            case 2:
                return ((n3a) ((pae) this.b.getValue())).a().limitedParallelism(1, "call_chat_observing");
            case 3:
                return udd.C((Context) this.b.getValue());
            case 4:
                return ((o7a) this.b.getValue()).j(true);
            case 5:
                return ((Context) this.b.getValue()).getString(dtb.call_notification_name_temp);
            case 6:
                return ((Context) this.b.getValue()).getString(dtb.call_notification_incoming_call);
            case 7:
                return ((Context) this.b.getValue()).getString(dtb.call_notification_incoming_video_call);
            case 8:
                return ((Context) this.b.getValue()).getString(dtb.call_notification_active_call);
            case 9:
                return ((n3a) ((pae) this.b.getValue())).b();
            case 10:
                return ((OneMeRoomDatabase) ((c9a) this.b.getValue()).m()).M();
            case 11:
                return Boolean.valueOf(((hb2) this.b.getValue()).d());
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return ((n3a) ((pae) this.b.getValue())).b();
            case 13:
                return ((xr0) this.b.getValue()).a(LockFreeTaskQueueCore.MIN_ADD_SPIN_CAPACITY);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                pw9 pw9VarA = ((qw9) this.b.getValue()).a();
                pw9VarA.f = false;
                return new qw9(pw9VarA);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((xzc) this.b.getValue()).getClass();
                return pyb.c;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                vqc vqcVar = (vqc) ((xzc) this.b.getValue());
                vqcVar.getClass();
                int iO = (int) vqcVar.o(PmsKey.f80msggetreactionspagesize, 40);
                return Integer.valueOf(iO > 0 ? iO : 40);
            case LangUtils.HASH_SEED /* 17 */:
                return new pd0(this.b);
            case 18:
                return new pd0(this.b);
            case 19:
                vqc vqcVar2 = (vqc) ((xzc) this.b.getValue());
                vqcVar2.getClass();
                List<Integer> listN = vqcVar2.n(PmsKey.f3analyticspermissions, Collections.emptyList());
                EnumSet enumSetNoneOf = EnumSet.noneOf(fn7.class);
                for (Integer num : listN) {
                    lk9 lk9Var = fn7.a;
                    int iIntValue = num.intValue();
                    lk9Var.getClass();
                    Iterator it = fn7.o.iterator();
                    while (true) {
                        u1 u1Var = (u1) it;
                        if (u1Var.hasNext()) {
                            next = u1Var.next();
                            ((fn7) next).getClass();
                            if (10 == iIntValue) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    fn7 fn7Var = (fn7) next;
                    if (fn7Var != null) {
                        enumSetNoneOf.add(fn7Var);
                    }
                }
                return enumSetNoneOf;
            case 20:
                return ((x4a) this.b.getValue()).b();
            case 21:
                return new dy(new File(((mg5) ((bf5) this.b.getValue())).c(), "chats_v2"), null);
            case 22:
                return new dy(new File(((mg5) ((bf5) this.b.getValue())).c(), "folders_v1"), null);
            case 23:
                return new pd0(this.b);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return (SensorManager) ((Context) this.b.getValue()).getSystemService("sensor");
            case 25:
                return (PowerManager) ((Context) this.b.getValue()).getSystemService("power");
            case 26:
                return ((nbe) ((mbe) this.b.getValue())).a();
            case 27:
                return (ScheduledExecutorService) ((x4a) this.b.getValue()).l.getValue();
            case 28:
                return (ScheduledExecutorService) ((x4a) this.b.getValue()).l.getValue();
            default:
                x4a x4aVar = (x4a) this.b.getValue();
                return x4aVar.h(x4aVar.e(1, "ONEME_FB_BLOCK", Runtime.getRuntime().availableProcessors(), 1), "ONEME_FB_BLOCK");
        }
    }

    public /* synthetic */ xq(int i, t97 t97Var) {
        this.a = i;
        this.b = t97Var;
    }
}
