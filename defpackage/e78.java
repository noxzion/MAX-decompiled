package defpackage;

import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import one.me.chats.search.ChatsListSearchScreen;
import one.me.chats.search.views.ClearRecentSearchBottomSheet;
import one.me.keyboardmedia.MediaKeyboardWidget;
import one.me.keyboardmedia.stickers.KeyboardStickersWidget;
import one.me.sdk.bottomsheet.BottomSheetWidget;
import one.me.sdk.bottomsheet.ConfirmationBottomSheet;
import one.me.sdk.messagewrite.MessageWriteWidget;
import one.me.webapp.rootscreen.WebAppRootScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class e78 extends x26 implements s16 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e78(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.a = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v30, types: [rr3] */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49, types: [rr3] */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r1v64 */
    @Override // defpackage.s16
    public final Object invoke() {
        tf3 tf3VarK;
        sgc sgcVarS;
        dq8 dq8Var = dq8.a;
        eq8 eq8Var = eq8.a;
        int i = 3;
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                MediaKeyboardWidget mediaKeyboardWidget = (MediaKeyboardWidget) this.receiver;
                ObjectAnimator objectAnimator = mediaKeyboardWidget.E0;
                if ((objectAnimator == null || !objectAnimator.isRunning()) && mediaKeyboardWidget.m0().getTranslationY() != mediaKeyboardWidget.m0().getHeight()) {
                    ObjectAnimator objectAnimator2 = mediaKeyboardWidget.E0;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(mediaKeyboardWidget.m0(), (Property<View, Float>) View.TRANSLATION_Y, mediaKeyboardWidget.m0().getTranslationY(), mediaKeyboardWidget.m0().getHeight());
                    objectAnimatorOfFloat.setDuration(200L);
                    objectAnimatorOfFloat.start();
                    mediaKeyboardWidget.E0 = objectAnimatorOfFloat;
                    break;
                }
                break;
            case 1:
                MessageWriteWidget messageWriteWidget = (MessageWriteWidget) this.receiver;
                k77[] k77VarArr = MessageWriteWidget.J0;
                messageWriteWidget.X.f.k = messageWriteWidget.p0().getText();
                messageWriteWidget.u0().K0.m(null, new pg9());
                break;
            case 2:
                MessageWriteWidget messageWriteWidget2 = (MessageWriteWidget) this.receiver;
                if (!ek8.L(messageWriteWidget2.B0) || (!hhd.f(messageWriteWidget2.p0().getSendActionState(), eq8Var) && !hhd.f(messageWriteWidget2.p0().getSendActionState(), dq8Var))) {
                    CharSequence text = messageWriteWidget2.p0().getText();
                    if ((text != null && text.length() != 0) || messageWriteWidget2.p0().getEmojiExpandableState() == zp8.a) {
                        messageWriteWidget2.z0();
                        break;
                    } else {
                        nu8.z(messageWriteWidget2.u0(), 0, 3);
                        break;
                    }
                } else {
                    messageWriteWidget2.x0();
                    break;
                }
                break;
            case 3:
                MessageWriteWidget messageWriteWidget3 = (MessageWriteWidget) this.receiver;
                k77[] k77VarArr2 = MessageWriteWidget.J0;
                CharSequence text2 = messageWriteWidget3.p0().getText();
                if ((text2 != null && !h0e.c0(text2)) || messageWriteWidget3.u0().t()) {
                    if (!ek8.L(messageWriteWidget3.B0) || (!hhd.f(messageWriteWidget3.p0().getSendActionState(), eq8Var) && !hhd.f(messageWriteWidget3.p0().getSendActionState(), dq8Var))) {
                        messageWriteWidget3.u0().B(text2, true);
                        messageWriteWidget3.p0().setText(null);
                        break;
                    } else {
                        messageWriteWidget3.x0();
                        break;
                    }
                }
                break;
            case 4:
                i22 i22Var = (i22) ((nu8) this.receiver).b.getValue();
                if (i22Var != null && (tf3VarK = i22Var.k()) != null) {
                    long jN = tf3VarK.n();
                    mt8 mt8Var = mt8.c;
                    Long lValueOf = Long.valueOf(i22Var.a);
                    d34 d34VarP1 = mt8Var.P1();
                    mn mnVar = new mn(12);
                    mnVar.b = ":webapp:root";
                    mnVar.T(Long.valueOf(jN), "bot_id");
                    mnVar.T("start_button", "entry_point");
                    mnVar.T(lValueOf, "chat_id");
                    d34VarP1.c(mnVar.u(), null);
                    break;
                }
                break;
            case 5:
                ((ex9) this.receiver).f();
                break;
            case 6:
                ((ex9) this.receiver).f();
                break;
            case 7:
                break;
            case 8:
                ChatsListSearchScreen chatsListSearchScreen = ((es2) this.receiver).a;
                bm3.p(chatsListSearchScreen);
                k77[] k77VarArr3 = BottomSheetWidget.B0;
                ClearRecentSearchBottomSheet clearRecentSearchBottomSheet = new ClearRecentSearchBottomSheet();
                clearRecentSearchBottomSheet.setTargetController(chatsListSearchScreen);
                ?? parentController = chatsListSearchScreen;
                while (parentController.getParentController() != null) {
                    parentController = parentController.getParentController();
                }
                ygc ygcVar = parentController instanceof ygc ? (ygc) parentController : null;
                sgcVarS = ygcVar != null ? ygcVar.S() : null;
                clearRecentSearchBottomSheet.y0(chatsListSearchScreen);
                if (sgcVarS != null) {
                    vgc vgcVar = new vgc(clearRecentSearchBottomSheet, null, null, null, false, -1);
                    rf0.k(false, vgcVar, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar);
                    break;
                }
                break;
            case 9:
                v4d v4dVar = (v4d) this.receiver;
                String str = ((u9d) v4dVar.D0.getValue()).b;
                l05 l05Var = v4dVar.B0;
                if (str != null) {
                    Long lT = v4dVar.t();
                    if (lT != null) {
                        taf.o(l05Var, new q8d(lT.longValue()));
                        break;
                    }
                } else {
                    taf.o(l05Var, m8d.b);
                    break;
                }
                break;
            case 10:
                v4d v4dVar2 = (v4d) this.receiver;
                ap3 ap3Var = (ap3) v4dVar2.c.a.getValue();
                di3 di3Var = ap3Var.a;
                tf3 tf3VarI = di3Var.i(((j2b) di3Var.h).a.s(), false);
                if (tf3VarI == null) {
                    tf3VarI = ap3Var.a(((Number) ap3Var.b.getValue()).longValue());
                }
                taf.o(v4dVar2.C0, new v7d(tf3VarI.g(), new hge(zaa.v)));
                break;
            case 11:
                v4d v4dVar3 = (v4d) this.receiver;
                ap3 ap3Var2 = (ap3) v4dVar3.c.a.getValue();
                di3 di3Var2 = ap3Var2.a;
                tf3 tf3VarI2 = di3Var2.i(((j2b) di3Var2.h).a.s(), false);
                if (tf3VarI2 == null) {
                    tf3VarI2 = ap3Var2.a(((Number) ap3Var2.b.getValue()).longValue());
                }
                taf.o(v4dVar3.C0, new v7d(us8.i(tf3VarI2.o(), "+"), new hge(zaa.w)));
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k87 k87Var = (k87) this.receiver;
                k87Var.getClass();
                b87 b87Var = b87.c;
                long j = k87Var.b.getLong("arg_key_chat_id");
                b87Var.P1().b(":stickers/search?chat_id=" + j, null);
                break;
            case 13:
                k87 k87Var2 = (k87) this.receiver;
                k87Var2.getClass();
                k77[] k77VarArr4 = KeyboardStickersWidget.x0;
                KeyboardStickersWidget keyboardStickersWidget = k87Var2.a;
                keyboardStickersWidget.getClass();
                k77[] k77VarArr5 = BottomSheetWidget.B0;
                jc3 jc3VarC = rf0.c(y5a.o, 6, null);
                jc3VarC.a(new kc3(x5a.g, new hge(y5a.m), 1, false), new kc3(x5a.h, new hge(y5a.n), 2, false));
                ConfirmationBottomSheet confirmationBottomSheetE = jc3VarC.e();
                confirmationBottomSheetE.setTargetController(keyboardStickersWidget);
                ?? parentController2 = keyboardStickersWidget;
                while (parentController2.getParentController() != null) {
                    parentController2 = parentController2.getParentController();
                }
                ygc ygcVar2 = parentController2 instanceof ygc ? (ygc) parentController2 : null;
                sgcVarS = ygcVar2 != null ? ygcVar2.S() : null;
                confirmationBottomSheetE.y0(keyboardStickersWidget);
                if (sgcVarS != null) {
                    vgc vgcVar2 = new vgc(confirmationBottomSheetE, null, null, null, false, -1);
                    rf0.k(false, vgcVar2, true, "BottomSheetWidget");
                    sgcVarS.G(vgcVar2);
                    break;
                }
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                y6e y6eVar = (y6e) this.receiver;
                y6eVar.f = false;
                y6eVar.g = -1.0f;
                y6eVar.h = -1.0f;
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((q4e) this.receiver).close();
                break;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                break;
            case LangUtils.HASH_SEED /* 17 */:
                zgf zgfVarS = ((kmf) this.receiver).s();
                xs7.E(zgfVarS.c, ((n3a) zgfVarS.e()).a(), null, new egf(zgfVarS, null), 2);
                break;
            case 18:
                zgf zgfVarS2 = ((kmf) this.receiver).s();
                zgfVarS2.getClass();
                xs7.E(zgfVarS2.c, null, null, new dgf(zgfVarS2, null), 3);
                break;
            case 19:
                WebAppRootScreen webAppRootScreen = (WebAppRootScreen) this.receiver;
                k77[] k77VarArr6 = WebAppRootScreen.K0;
                webAppRootScreen.getClass();
                uld uldVar = uld.Z;
                k77 k77Var = WebAppRootScreen.K0[1];
                break;
            case 20:
                anf anfVar = (anf) this.receiver;
                xs7.E(anfVar.a, ((n3a) ((pae) anfVar.w0.getValue())).b(), null, new ymf(anfVar, null), 2);
                break;
            case 21:
                ((anf) this.receiver).getClass();
                break;
            default:
                ((Runnable) this.receiver).run();
                break;
        }
        return jueVar;
    }
}
