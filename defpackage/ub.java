package defpackage;

import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.NoWhenBranchMatchedException;
import one.me.appearancesettings.AppearanceSettingsScreen;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.chatscreen.chatstatus.ChatStatusBottomWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.folders.edit.FolderEditScreen;
import one.me.keyboardmedia.emoji.KeyboardEmojiWidget;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.contextmenu.popup.ContextMenuPopupWindow;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class ub implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ub(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ru3 ru3Var = ru3.b;
        ph phVar = null;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                ((u16) obj2).invoke(Long.valueOf(((fa) obj).a));
                return;
            case 1:
                k77[] k77VarArr = AppearanceSettingsScreen.Z;
                eba ebaVar = (eba) obj2;
                if (ebaVar.getValue() != 1.0f) {
                    lp.K((TextView) obj, ie6.CONTEXT_CLICK);
                }
                ebaVar.setValue(1.0f);
                return;
            case 2:
                ((zk0) obj2).K0.invoke((rr5) obj);
                return;
            case 3:
                long itemId = ((pg7) obj).getItemId();
                k77[] k77VarArr2 = CallLinkInfoScreen.F0;
                ((CallLinkInfoScreen) ((c9) obj2).b).m0().q(itemId);
                return;
            case 4:
                fd1 fd1Var = (fd1) obj2;
                nfc nfcVar = fd1Var.J0;
                if (nfcVar != null) {
                    fd1Var.h();
                    k77[] k77VarArr3 = CallOpponentsListWidget.L0;
                    yl1 yl1Var = ((CallOpponentsListWidget) nfcVar.b).p0().b;
                    yl1Var.h.o1(yl1Var, yl1.k[0], xs7.D((ou3) yl1Var.a.invoke(), ((n3a) ((pae) yl1Var.c.getValue())).b(), ru3Var, new xl1(yl1Var, ((le1) obj).a, null)));
                    return;
                }
                return;
            case 5:
                int[] iArr = new int[2];
                AppCompatImageView appCompatImageView = (AppCompatImageView) obj2;
                appCompatImageView.getLocationOnScreen(iArr);
                Point point = new Point(iArr[0], iArr[1]);
                point.y = appCompatImageView.getHeight() + point.y;
                zj1 zj1Var = (zj1) obj;
                yj1 yj1Var = zj1Var.Q0;
                if (yj1Var != null) {
                    le1 le1Var = zj1Var.V0;
                    smc smcVar = CallScreen.T0;
                    ((CallScreen) ((e3) yj1Var).a).z0().x(le1Var, point);
                    return;
                }
                return;
            case 6:
                View.OnClickListener onClickListener = (View.OnClickListener) obj2;
                if (onClickListener != null) {
                    onClickListener.onClick((hy1) obj);
                    return;
                }
                return;
            case 7:
                ((u16) ((bd1) obj2).K0).invoke(((CharSequence) obj).toString());
                return;
            case 8:
                CharSequence text = ((d12) obj).L0.getText();
                if (text == null) {
                    return;
                }
                ((u16) obj2).invoke(text);
                return;
            case 9:
                ((u16) obj2).invoke((jh8) obj);
                return;
            case 10:
                ((u16) obj2).invoke((g32) obj);
                return;
            case 11:
                ((u16) obj2).invoke((oh8) obj);
                return;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                ((u16) obj2).invoke((qh8) obj);
                return;
            case 13:
                ((u16) obj2).invoke((rn2) obj);
                return;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr4 = ChatStatusBottomWidget.c;
                ChatStatusBottomWidget chatStatusBottomWidget = (ChatStatusBottomWidget) obj2;
                switch (vn2.$EnumSwitchMapping$0[((un2) obj).ordinal()]) {
                    case -1:
                    case 9:
                        return;
                    case 0:
                    default:
                        throw new NoWhenBranchMatchedException();
                    case 1:
                        nn2 nn2VarL0 = chatStatusBottomWidget.l0();
                        taf.n(nn2VarL0, ((n3a) nn2VarL0.u()).b(), null, new lm2(nn2VarL0, null), 2);
                        return;
                    case 2:
                        nn2 nn2VarL02 = chatStatusBottomWidget.l0();
                        nn2VarL02.getClass();
                        taf.n(nn2VarL02, null, null, new mn2(nn2VarL02, null), 3);
                        return;
                    case 3:
                        chatStatusBottomWidget.l0().x();
                        return;
                    case 4:
                        nn2 nn2VarL03 = chatStatusBottomWidget.l0();
                        nn2VarL03.T0.o1(nn2VarL03, nn2.g1[7], xs7.D(nn2VarL03.a, ((n3a) nn2VarL03.u()).b(), ru3Var, new nm2(nn2VarL03, null)));
                        return;
                    case 5:
                        nn2 nn2VarL04 = chatStatusBottomWidget.l0();
                        nn2VarL04.U0.o1(nn2VarL04, nn2.g1[8], xs7.D(nn2VarL04.a, ((n3a) nn2VarL04.u()).b(), ru3Var, new jn2(nn2VarL04, null)));
                        return;
                    case 6:
                        nn2 nn2VarL05 = chatStatusBottomWidget.l0();
                        taf.n(nn2VarL05, ((n3a) nn2VarL05.u()).b(), null, new qm2(nn2VarL05, null), 2);
                        return;
                    case 7:
                        nn2 nn2VarL06 = chatStatusBottomWidget.l0();
                        i22 i22Var = (i22) nn2VarL06.Z0.a.getValue();
                        String strP = i22Var != null ? i22Var.p() : null;
                        taf.o(nn2VarL06.c1, new am2(new jge(k2a.e, cs.g0(new Object[]{strP != null ? strP : ""})), p23.B(new kc3(j2a.s, new hge(k2a.d), 1, false), new kc3(j2a.q, new hge(k2a.a), 2, false))));
                        return;
                    case 8:
                        nn2 nn2VarL07 = chatStatusBottomWidget.l0();
                        i22 i22Var2 = (i22) nn2VarL07.Z0.a.getValue();
                        String strP2 = i22Var2 != null ? i22Var2.p() : null;
                        taf.o(nn2VarL07.c1, new am2(new jge(k2a.c, cs.g0(new Object[]{strP2 != null ? strP2 : ""})), p23.B(new kc3(j2a.r, new hge(k2a.b), 1, false), new kc3(j2a.q, new hge(k2a.a), 2, false))));
                        return;
                }
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((u16) obj2).invoke(Long.valueOf(((pi2) obj).a));
                return;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                ((gz2) obj2).J0.toggle();
                ((View.OnClickListener) obj).onClick(view);
                return;
            case LangUtils.HASH_SEED /* 17 */:
                ((u16) obj2).invoke(Long.valueOf(((lk3) obj).a));
                return;
            case 18:
                ((u16) obj2).invoke((fn3) obj);
                return;
            case 19:
                sn3 sn3Var = ((bo3) obj2).J0;
                int i = ((un3) obj).a;
                sn3Var.getClass();
                return;
            case 20:
                sn3 sn3Var2 = ((po3) obj2).J0;
                int i2 = ((un3) obj).a;
                sn3Var2.getClass();
                return;
            case 21:
                k77[] k77VarArr5 = ContextMenuPopupWindow.y0;
                ContextMenuPopupWindow contextMenuPopupWindow = (ContextMenuPopupWindow) obj2;
                contextMenuPopupWindow.getClass();
                k77[] k77VarArr6 = ContextMenuPopupWindow.y0;
                k77 k77Var = k77VarArr6[6];
                jr jrVar = contextMenuPopupWindow.Z;
                if (!((Boolean) jrVar.a(contextMenuPopupWindow)).booleanValue()) {
                    k77 k77Var2 = k77VarArr6[6];
                    jrVar.b(contextMenuPopupWindow, Boolean.TRUE);
                    rr3 targetController = contextMenuPopupWindow.getTargetController();
                    tq3 tq3Var = targetController instanceof tq3 ? (tq3) targetController : null;
                    if (tq3Var != null) {
                        k77 k77Var3 = k77VarArr6[0];
                        tq3Var.y(((pq3) obj).a, (Bundle) contextMenuPopupWindow.a.a(contextMenuPopupWindow));
                    }
                }
                contextMenuPopupWindow.dismiss();
                return;
            case 22:
                ((oq3) obj2).e.invoke();
                zq3 zq3Var = (zq3) obj;
                if (zq3Var.c) {
                    zq3Var.dismiss();
                    return;
                }
                return;
            case 23:
                ((u16) obj2).invoke((pq3) obj);
                return;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                lv1 lv1Var = ((ir3) obj2).M0;
                if (lv1Var != null) {
                    long j = ((fr8) obj).a;
                    k77[] k77VarArr7 = MessagesListWidget.b1;
                    zz8 zz8VarT0 = ((MessagesListWidget) lv1Var.b).t0();
                    zz8VarT0.K(xs7.D(zz8VarT0.a, zz8VarT0.G0, ru3Var, new ez8(zz8VarT0, j, null)));
                    return;
                }
                return;
            case 25:
                ((u16) obj2).invoke(Integer.valueOf(((qv3) obj).a));
                return;
            case 26:
                ku4 ku4Var = ((ht4) obj2).J0;
                if (ku4Var != null) {
                    KeyboardEmojiWidget keyboardEmojiWidget = (KeyboardEmojiWidget) ((u5g) obj).b;
                    View view2 = keyboardEmojiWidget.getView();
                    if (view2 != null) {
                        lp.K(view2, ie6.KEYBOARD_TAP);
                    }
                    u68 u68Var = (u68) keyboardEmojiWidget.b.getValue();
                    long j2 = ku4Var.Y;
                    if (j2 != 0) {
                        phVar = (ph) ((gj) u68Var.o.getValue()).i(j2).getValue();
                    } else {
                        u68Var.getClass();
                    }
                    CharSequence charSequence = ku4Var.c;
                    taf.o(u68Var.X, new o68(phVar != null ? u68Var.b.d(j2, phVar.c, phVar.e, charSequence, a24.X(20 * dh4.c().getDisplayMetrics().density)) : u68Var.b.b(a24.X(20 * dh4.c().getDisplayMetrics().density), charSequence)));
                    return;
                }
                return;
            case 27:
                ev4 ev4Var = (ev4) obj;
                hx1 hx1Var = ev4Var.N0;
                if (hx1Var != null) {
                    ((ViewGroup) ev4Var.a).setBackground(ev4Var.J0);
                    ((u16) obj2).invoke(Integer.valueOf(hx1Var.a));
                    return;
                }
                return;
            case 28:
                rq5 rq5VarM0 = ((FolderEditScreen) ((np5) obj2)).m0();
                taf.n(rq5VarM0, ((n3a) rq5VarM0.o).b(), null, new mq5(rq5VarM0, ((tq5) obj).a, null), 2);
                return;
            default:
                ((zk0) obj2).K0.invoke((rr5) obj);
                return;
        }
    }

    public /* synthetic */ ub(Object obj, u16 u16Var, int i) {
        this.a = i;
        this.c = obj;
        this.b = u16Var;
    }
}
