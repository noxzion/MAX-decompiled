package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import androidx.appcompat.widget.AppCompatCheckBox;
import java.util.concurrent.atomic.AtomicBoolean;
import one.me.calls.ui.ui.incoming.CallIncomingScreen;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.chats.tab.ChatsTabWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.folders.edit.FolderEditScreen;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.main.MainScreen;
import one.me.profile.screens.media.ChatMediaTabWidget;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class vz0 extends x26 implements s16 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vz0(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.a = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s16
    public final Object invoke() {
        grd grdVar;
        Object value;
        vye vyeVar = vye.c;
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                return Boolean.valueOf(((i03) ((f03) this.receiver)).g.getBoolean("app.calls_sdk.logging.webrtc", false));
            case 1:
                p71 p71Var = (p71) this.receiver;
                ((ep1) p71Var.X).w(fe6.c);
                do {
                    grdVar = p71Var.x0;
                    value = grdVar.getValue();
                } while (!grdVar.b(value, new m71(false)));
                return jueVar;
            case 2:
                CallIncomingScreen callIncomingScreen = (CallIncomingScreen) this.receiver;
                mk9 mk9Var = CallIncomingScreen.Z;
                qna qnaVar = (qna) callIncomingScreen.o.getValue();
                String[] strArr = qna.h;
                if (qnaVar.b(strArr)) {
                    callIncomingScreen.l0().q();
                } else {
                    iq1 iq1Var = (iq1) callIncomingScreen.X.getValue();
                    ep1 ep1Var = (ep1) callIncomingScreen.a;
                    String str = ep1Var.k().c;
                    boolean z = ep1Var.k().h;
                    iq1Var.getClass();
                    iq1.c(iq1Var, "REQUEST_PERMISSION_MIC", str, "BEFORE_JOIN", null, null, null, z, 56);
                    qna qnaVar2 = (qna) callIncomingScreen.o.getValue();
                    jrf jrfVar = (jrf) callIncomingScreen.Y.getValue();
                    int i = r1a.E;
                    qnaVar2.getClass();
                    int i2 = iub.permissions_audio_title;
                    int i3 = baa.g;
                    if (qna.i(jrfVar, strArr)) {
                        jrfVar.c(strArr, 160, i2, i, i3);
                    } else {
                        qnaVar2.f(jrfVar, strArr, 160);
                    }
                }
                return jueVar;
            case 3:
                ((aj1) this.receiver).c.m(vyeVar);
                return jueVar;
            case 4:
                ((aj1) this.receiver).c.m(vyeVar);
                return jueVar;
            case 5:
                y22 y22Var = (y22) this.receiver;
                return ez3.z(ez3.J(new zi1(new ik5(((aw2) ((bv2) y22Var.c.getValue())).m(y22Var.b), 2), 5), ((n3a) ((pae) y22Var.X.getValue())).b()));
            case 6:
                return ChatMediaTabWidget.l0((ChatMediaTabWidget) this.receiver);
            case 7:
                return ((di2) this.receiver).s();
            case 8:
                return ((di2) this.receiver).s();
            case 9:
                ChatsListSearchScreen chatsListSearchScreen = (ChatsListSearchScreen) this.receiver;
                k77[] k77VarArr = ChatsListSearchScreen.N0;
                int iOrdinal = ((js2) chatsListSearchScreen.m0().J0.a.getValue()).a.ordinal();
                return (iOrdinal == 3 || iOrdinal == 4) ? mnc.CHATS_LIST_SEARCH_RESULT : mnc.CHATS_LIST_SEARCH_INITIAL;
            case 10:
                return kh3.B((kh3) this.receiver);
            case 11:
                return kh3.y((kh3) this.receiver);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                kh3 kh3Var = (kh3) this.receiver;
                kh3Var.getClass();
                bf3 bf3Var = new bf3();
                bf3Var.c(kh3Var);
                int id = kh3Var.L0.getId();
                bf3Var.d(id, 3, 0, 3);
                bf3Var.d(id, 4, 0, 4);
                bf3Var.d(id, 6, 0, 6);
                new hw9(bf3Var, 6, id, 4).e(0);
                bf3Var.d(id, 7, 0, 7);
                new hw9(bf3Var, 7, id, 4).e(0);
                bf3Var.g(id).d.l0 = true;
                return bf3Var;
            case 13:
                return kh3.C((kh3) this.receiver);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return kh3.F((kh3) this.receiver);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return kh3.A((kh3) this.receiver);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return kh3.G((kh3) this.receiver);
            case LangUtils.HASH_SEED /* 17 */:
                return kh3.I((kh3) this.receiver);
            case 18:
                return kh3.J((kh3) this.receiver);
            case 19:
                kh3 kh3Var2 = (kh3) this.receiver;
                kh3Var2.getClass();
                bf3 bf3Var2 = new bf3();
                bf3Var2.c(kh3Var2);
                t97 t97Var = kh3Var2.T0;
                boolean zL = ek8.L(t97Var);
                mz9 mz9Var = kh3Var2.K0;
                if (zL) {
                    og0 og0Var = new og0(((AppCompatCheckBox) t97Var.getValue()).getId(), 4, bf3Var2);
                    og0Var.G(0);
                    og0Var.e(0);
                    og0Var.D(0);
                    og0Var.q(mz9Var.getId());
                }
                og0 og0Var2 = new og0(mz9Var.getId(), 4, bf3Var2);
                og0Var2.G(0);
                og0Var2.e(0);
                if (ek8.L(t97Var)) {
                    hr1.q(12, dh4.c().getDisplayMetrics().density, og0Var2.C(((AppCompatCheckBox) t97Var.getValue()).getId()));
                } else {
                    og0Var2.D(0);
                }
                return bf3Var2;
            case 20:
                ((jo3) this.receiver).P();
                return jueVar;
            case 21:
                ((jo3) this.receiver).P();
                return jueVar;
            case 22:
                return Boolean.valueOf(((i03) ((f03) this.receiver)).g.getBoolean("app.disable_in_app_review_time_condition", false));
            case 23:
                return Boolean.valueOf(((i03) ((f03) this.receiver)).g.getBoolean("app.enable_in_app_review_not_from_market_build", false));
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return Boolean.valueOf(((i03) ((f03) this.receiver)).g.getBoolean("web_app:ssl_check", false));
            case 25:
                rq5 rq5VarM0 = ((FolderEditScreen) ((np5) this.receiver)).m0();
                rq5VarM0.F0.o1(rq5VarM0, rq5.H0[0], xs7.D(rq5VarM0.a, ((n3a) rq5VarM0.o).a(), ru3.b, new jq5(rq5VarM0, null)));
                return jueVar;
            case 26:
                return Boolean.valueOf(((AtomicBoolean) this.receiver).get());
            case 27:
                MainScreen mainScreen = (MainScreen) this.receiver;
                j06 j06Var = MainScreen.Z;
                m0a m0aVar = mainScreen.q0().o;
                sgc sgcVarO0 = mainScreen.o0();
                if (sgcVarO0 == null) {
                    return mainScreen.p0();
                }
                rr3 rr3VarG = sgcVarO0.g(m0aVar.d);
                rg9 rg9Var = rr3VarG instanceof rg9 ? (rg9) rr3VarG : null;
                return rg9Var == null ? mainScreen.p0() : rg9Var.o();
            case 28:
                MainScreen mainScreen2 = (MainScreen) this.receiver;
                j06 j06Var2 = MainScreen.Z;
                m0a m0aVar2 = mainScreen2.q0().o;
                sgc sgcVarO02 = mainScreen2.o0();
                if (sgcVarO02 == null) {
                    return eja.e;
                }
                rr3 rr3VarG2 = sgcVarO02.g(m0aVar2.d);
                qg9 qg9Var = rr3VarG2 instanceof qg9 ? (qg9) rr3VarG2 : null;
                return qg9Var == null ? eja.e : ((ChatsTabWidget) qg9Var).q0();
            default:
                MediaKeyboardWidget mediaKeyboardWidget = (MediaKeyboardWidget) this.receiver;
                ObjectAnimator objectAnimator = mediaKeyboardWidget.E0;
                if ((objectAnimator == null || !objectAnimator.isRunning()) && mediaKeyboardWidget.m0().getTranslationY() != 0.0f) {
                    ObjectAnimator objectAnimator2 = mediaKeyboardWidget.E0;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(mediaKeyboardWidget.m0(), (Property<View, Float>) View.TRANSLATION_Y, mediaKeyboardWidget.m0().getTranslationY(), 0.0f);
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                    mediaKeyboardWidget.E0 = objectAnimatorOfFloat;
                }
                return jueVar;
        }
    }
}
