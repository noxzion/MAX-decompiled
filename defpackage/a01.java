package defpackage;

import android.animation.AnimatorSet;
import android.graphics.drawable.ColorDrawable;
import java.util.Collections;
import java.util.function.ToLongFunction;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.calllist.ui.page.CallHistoryPageScreen;
import one.me.calls.ui.bottomsheet.more.CallMoreBottomSheet;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.calls.ui.bottomsheet.previewjoinlink.CallJoinLinkPreviewWidget;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.calls.ui.ui.call.panels.CallEventsWidget;
import one.me.calls.ui.ui.incoming.CallIncomingScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class a01 implements s16 {
    public final /* synthetic */ int a;

    public /* synthetic */ a01(int i) {
        this.a = i;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        oed oedVar = oed.a;
        int i = 0;
        switch (this.a) {
            case 0:
                int i2 = f01.Y0;
                return -231920335;
            case 1:
                return Boolean.valueOf(((kb5) ((jb5) bh1.a.getAccessor().d(jb5.class).getValue())).r());
            case 2:
                float f = dh4.c().getDisplayMetrics().density * 32.0f;
                return new float[]{f, f, f, f, f, f, f, f};
            case 3:
                return new AnimatorSet();
            case 4:
                return z11.a.c();
            case 5:
                return new q75(50L);
            case 6:
                return new q75(50L);
            case 7:
                float f2 = dh4.c().getDisplayMetrics().density * 40.0f;
                return new float[]{f2, f2, f2, f2, f2, f2, f2, f2};
            case 8:
                int i3 = CallEventsWidget.X;
                bh1 bh1Var = bh1.a;
                return new r41(bh1Var.b(), bh1Var.getAccessor().d(xk1.class), (pae) bh1Var.getAccessor().c(pae.class), z11.a.b());
            case 9:
                kk9 kk9Var = CallHistoryPageScreen.y0;
                return Collections.singletonList(new pq3(0, new hge(ctb.call_history_item_call_context_action_remove), Integer.valueOf(j9a.J), Integer.valueOf(bnb.ic_delete_22), Integer.valueOf(j9a.F)));
            case 10:
                j61.c.Z1(null, null, null);
                return jue.a;
            case 11:
                mk9 mk9Var = CallIncomingScreen.Z;
                return (qna) z11.a.getAccessor().c(qna.class);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new xh1();
            case 13:
                return new ColorDrawable(0);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr = CallJoinLinkPreviewWidget.F0;
                return mnc.CALL_JOIN_LINK_PREVIEW;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                k77[] k77VarArr2 = CallLinkInfoScreen.F0;
                return mnc.CALL_CREATE_GROUP_LINK;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr3 = CallMoreBottomSheet.B0;
                return new w4c();
            case LangUtils.HASH_SEED /* 17 */:
                zo4 zo4Var = new zo4(11);
                final hd1 hd1Var = new hd1(i);
                return zo4Var.thenComparingLong(new ToLongFunction() { // from class: id1
                    @Override // java.util.function.ToLongFunction
                    public final long applyAsLong(Object obj) {
                        return ((Number) hd1Var.invoke(obj)).longValue();
                    }
                }).thenComparing(new zo4(12)).reversed();
            case 18:
                k77[] k77VarArr4 = CallOpponentsListWidget.L0;
                return mnc.ADMIN_CALL_SETTINGS;
            case 19:
                k77[] k77VarArr5 = CallOpponentsListWidget.L0;
                return oedVar;
            case 20:
                k77[] k77VarArr6 = CallOpponentsListWidget.L0;
                float f3 = dh4.c().getDisplayMetrics().density * 12.0f;
                return new float[]{f3, f3, f3, f3, f3, f3, f3, f3};
            case 21:
                return z11.a.c();
            case 22:
                k77[] k77VarArr7 = cf1.B0;
                return 262952;
            case 23:
                k77[] k77VarArr8 = cf1.B0;
                return null;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                smc smcVar = CallScreen.T0;
                return (dj1) z11.a.getAccessor().c(dj1.class);
            case 25:
                smc smcVar2 = CallScreen.T0;
                return oedVar;
            case 26:
                smc smcVar3 = CallScreen.T0;
                return mnc.CALL;
            case 27:
                smc smcVar4 = CallScreen.T0;
                return new fna(z11.a.getAccessor().d(qna.class));
            case 28:
                smc smcVar5 = CallScreen.T0;
                return new ck1();
            default:
                return new f5f(z11.a.getAccessor().d(so1.class));
        }
    }
}
