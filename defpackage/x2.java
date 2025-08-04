package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.calls.ui.bottomsheet.more.CallMoreBottomSheet;
import one.me.calls.ui.bottomsheet.opponents.CallOpponentsListWidget;
import one.me.calls.ui.bottomsheet.previewjoinlink.CallJoinLinkPreviewWidget;
import one.me.calls.ui.ui.incoming.CallIncomingScreen;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.tab.ChatsTabWidget;
import one.me.chatscreen.ChatScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.profile.screens.media.ChatMediaListWidget;
import one.me.sdk.arch.Widget;
import one.me.sdk.messagewrite.MessageWriteWidget;
import one.me.sdk.richvector.EnhancedVectorDrawable;
import one.me.startconversation.chattitleicon.ChatTitleIconScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.views.widgets.VideoInfoTextView;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class x2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x2(jp3 jp3Var) {
        this.a = 29;
        t97 t97Var = mqc.q;
        this.b = jp3Var;
        this.c = t97Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        int i;
        String strConcat;
        int i2 = 8;
        int i3 = 1;
        g21 g21Var = null;
        byte b = 0;
        jue jueVar = jue.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = AbstractPickerScreen.w0;
                AbstractPickerScreen abstractPickerScreen = (AbstractPickerScreen) obj2;
                return new wra(abstractPickerScreen.v0((Bundle) obj), abstractPickerScreen.m0(), abstractPickerScreen.p0(), tp2.a.d());
            case 1:
                gye gyeVar = new gye((Context) obj2);
                gyeVar.setCallback(((zj) obj).x0);
                return gyeVar;
            case 2:
                return new ni7((t97) obj2, (aj7) ((dr) obj).F0.getValue());
            case 3:
                yzc yzcVar = ((j2b) ((g2b) ((v70) obj).b.getValue())).b;
                yzcVar.getClass();
                List listN = yzcVar.n(PmsKey.f20chatvideoautoplayparallelcount, hw4.a);
                int[] iArrR0 = listN.isEmpty() ? xzc.d : o23.r0(listN);
                if (iArrR0.length < 3) {
                    iArrR0 = xzc.d;
                }
                int iOrdinal = ((sma) obj2).a.ordinal();
                if (iOrdinal == 0) {
                    i = iArrR0[0];
                } else if (iOrdinal == 1) {
                    i = iArrR0[1];
                } else {
                    if (iOrdinal != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = iArrR0[2];
                }
                return Integer.valueOf(i);
            case 4:
                ibe ibeVar = (ibe) obj;
                ViewGroup viewGroup = (ViewGroup) ibeVar.b;
                View view = (View) ((u16) obj2).invoke((viewGroup != null ? viewGroup : null).getContext());
                ibeVar.Y(view);
                return view;
            case 5:
                ((e21) obj2).i((q7) obj);
                return jueVar;
            case 6:
                ((r41) obj2).b.c((j41) obj);
                return jueVar;
            case 7:
                Context context = (Context) obj2;
                TextView textView = new TextView(context);
                textView.setLayoutParams(new re3(-2, -2));
                nte.u.b(textView, yq4.b);
                textView.setTextColor(1895825407);
                textView.setMaxLines(1);
                textView.setEllipsize(TextUtils.TruncateAt.END);
                textView.setText(r1a.k0);
                Drawable drawableB = gq3.b(context, n1a.C);
                ArrayList arrayList = tge.a;
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB, (Drawable) null, (Drawable) null, (Drawable) null);
                textView.setVisibility(8);
                int iX = a24.X(6 * dh4.c().getDisplayMetrics().density);
                textView.setPadding(iX, iX, iX, iX);
                a24.Z(textView, 300L, new d5(i2, (r51) obj));
                return textView;
            case 8:
                mk9 mk9Var = CallIncomingScreen.Z;
                Bundle bundle = (Bundle) obj;
                long j = bundle.getLong("call_incoming_chat_id");
                String string = bundle.getString("call_incoming_name", "");
                String string2 = bundle.getString("call_incoming_avatar");
                boolean z = bundle.getBoolean("call_incoming_video");
                z11 z11Var = z11.a;
                CallIncomingScreen callIncomingScreen = (CallIncomingScreen) obj2;
                return new p71(z, j, string, string2, (n11) z11Var.getAccessor().c(n11.class), callIncomingScreen.a, z11Var.b(), (w6a) bh1.a.getAccessor().c(w6a.class), new xk1(callIncomingScreen.getContext()), (qz0) z11Var.getAccessor().c(qz0.class));
            case 9:
                k77[] k77VarArr2 = CallJoinLinkPreviewWidget.F0;
                String string3 = ((Bundle) obj).getString("call_join_link");
                if (string3 == null) {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
                CallJoinLinkPreviewWidget callJoinLinkPreviewWidget = (CallJoinLinkPreviewWidget) obj2;
                jrf jrfVar = callJoinLinkPreviewWidget.a;
                t97 t97Var = mqc.a;
                d4b d4bVar = new d4b(nqc.a.getAccessor().d(f03.class));
                bh1 bh1Var = bh1.a;
                return new ga1(string3, d4bVar, jrfVar, callJoinLinkPreviewWidget.b, bh1Var.getAccessor().d(pk.class), bh1Var.getAccessor().d(jp1.class), bh1Var.getAccessor().d(pae.class), bh1Var.getAccessor().d(iq1.class), bh1Var.getAccessor().d(ap3.class), bh1Var.getAccessor().d(r59.class));
            case 10:
                k77[] k77VarArr3 = CallLinkInfoScreen.F0;
                Bundle bundle2 = (Bundle) obj;
                Long lValueOf = (bundle2 == null || !bundle2.containsKey("id_param")) ? null : Long.valueOf(bundle2.getLong("id_param"));
                boolean z2 = bundle2 != null ? bundle2.getBoolean("is_link_call") : false;
                String string4 = bundle2 != null ? bundle2.getString("link_param", null) : null;
                String string5 = bundle2 != null ? bundle2.getString("title_param", null) : null;
                CallLinkInfoScreen callLinkInfoScreen = (CallLinkInfoScreen) obj2;
                Context context2 = callLinkInfoScreen.getContext();
                nu7 nu7Var = new nu7();
                nu7Var.a = context2;
                nu7Var.b = ez3.O(3, new c6(24, nu7Var));
                t97 t97Var2 = mqc.a;
                t97 t97Var3 = callLinkInfoScreen.a;
                return new jb1(z2, lValueOf, string4, string5, nu7Var, new nxc(t97Var3), new op1(t97Var3), (we1) callLinkInfoScreen.Y.getValue());
            case 11:
                jb1 jb1Var = (jb1) obj2;
                boolean z3 = ((za1) jb1Var.w0.a.getValue()).i;
                CharSequence charSequence = (CharSequence) obj;
                l05 l05Var = jb1Var.x0;
                if (z3) {
                    j61 j61Var = j61.c;
                    String string6 = charSequence.toString();
                    j61Var.getClass();
                    strConcat = ":call-join-link?link=".concat(string6);
                } else {
                    j61 j61Var2 = j61.c;
                    String string7 = charSequence.toString();
                    j61Var2.getClass();
                    strConcat = ":call-join-preview?link=".concat(string7);
                }
                rf0.j(strConcat, l05Var);
                return jueVar;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                k77[] k77VarArr4 = CallMoreBottomSheet.B0;
                gc1 gc1VarValueOf = gc1.valueOf(((Bundle) obj).getString("open_type", "UNDEFINE"));
                aj1 aj1Var = (aj1) ((CallMoreBottomSheet) obj2).w0.getValue();
                bh1 bh1Var2 = bh1.a;
                return new nc1(gc1VarValueOf, aj1Var, bh1Var2.getAccessor().d(xk1.class), bh1Var2.getAccessor().d(boc.class), bh1Var2.getAccessor().d(vx0.class), bh1Var2.getAccessor().d(jb5.class));
            case 13:
                fd1 fd1Var = (fd1) obj2;
                nfc nfcVar = fd1Var.J0;
                if (nfcVar != null) {
                    fd1Var.h();
                    k77[] k77VarArr5 = CallOpponentsListWidget.L0;
                    CallOpponentsListWidget callOpponentsListWidget = (CallOpponentsListWidget) nfcVar.b;
                    td1 td1VarP0 = callOpponentsListWidget.p0();
                    le1 le1Var = (le1) obj;
                    g21 g21VarA = td1VarP0.b.a(le1Var, null);
                    if (g21VarA != null) {
                        ((iq1) td1VarP0.y0.getValue()).a(le1Var.a, (LinkedHashMap) g21VarA.c);
                        g21Var = g21VarA;
                    }
                    if (g21Var != null) {
                        Point point = new Point(0, 0);
                        int[] iArr = new int[2];
                        View view2 = fd1Var.a;
                        view2.getLocationOnScreen(iArr);
                        int iP = me4.p(18, dh4.c().getDisplayMetrics().density, (jjd.o(callOpponentsListWidget.getContext()) - iArr[0]) - (view2.getWidth() / 2));
                        int i4 = iArr[1];
                        point.x = iP;
                        point.y = i4;
                        pfa.a(1).d().h(g21Var.a).b().f(iP, i4).e(g21Var.b).build().q(callOpponentsListWidget);
                    }
                }
                return jueVar;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                ik1.w((ik1) obj2, (ws7) obj);
                return jueVar;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return hl1.w((Context) obj2, (hl1) obj);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new mo1((ed3) obj2, (d5b) obj, 0);
            case LangUtils.HASH_SEED /* 17 */:
                ((ed3) obj2).e((dd3) ((t97) obj).getValue());
                return jueVar;
            case 18:
                EnhancedVectorDrawable enhancedVectorDrawable = new EnhancedVectorDrawable((Context) obj2, phc.I);
                xs7.P(enhancedVectorDrawable, "error", km4.y0.r((p32) obj).c().b.c);
                return enhancedVectorDrawable;
            case 19:
                k77[] k77VarArr6 = ChatMediaListWidget.w0;
                Bundle bundle3 = (Bundle) obj;
                long j2 = bundle3.getLong("chat_id");
                ie2 ie2VarN0 = ((ChatMediaListWidget) obj2).n0();
                p5b p5bVar = (p5b) i6b.a.getAccessor().c(p5b.class);
                long j3 = bundle3.getLong("chat_id");
                w4 w4Var = p5bVar.a;
                return new gf2(j2, ie2VarN0, new kc2(j3, (tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class)));
            case 20:
                VideoInfoTextView videoInfoTextView = new VideoInfoTextView((Context) obj2, null, 6);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 8388693;
                float f = 4;
                layoutParams.setMarginEnd(a24.X(dh4.c().getDisplayMetrics().density * f));
                layoutParams.bottomMargin = a24.X(f * dh4.c().getDisplayMetrics().density);
                if (videoInfoTextView.getParent() == null) {
                    ((td2) obj).addView(videoInfoTextView, layoutParams);
                }
                return videoInfoTextView;
            case 21:
                return new za2((gn8) obj2, ((j2b) ((g2b) obj)).e);
            case 22:
                k77[] k77VarArr7 = ChatScreen.n1;
                int iT = hr1.t(((it8) obj2).b);
                ChatScreen chatScreen = (ChatScreen) obj;
                if (iT == 1) {
                    MessageWriteWidget messageWriteWidgetC0 = chatScreen.C0();
                    if (messageWriteWidgetC0 != null) {
                        messageWriteWidgetC0.p0().e(true);
                    }
                } else if (iT == 2) {
                    nu8.y(chatScreen.B0(), false, false, 3);
                }
                return jueVar;
            case 23:
                k77[] k77VarArr8 = ChatTitleIconScreen.D0;
                k77 k77Var = ChatTitleIconScreen.D0[0];
                ChatTitleIconScreen chatTitleIconScreen = (ChatTitleIconScreen) obj2;
                long[] jArr = (long[]) chatTitleIconScreen.c.a(chatTitleIconScreen);
                Object objE = ek8.E((Bundle) obj, "create_type", kpd.class);
                if (objE != null) {
                    return new gp2(jArr, (kpd) ((Parcelable) objE));
                }
                throw new IllegalArgumentException(wn6.i("No value passed for key create_type of type ", kpd.class.getSimpleName(), " in bundle").toString());
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                l05 l05Var2 = ((fu2) obj2).Q0;
                zu2 zu2Var = zu2.c;
                String str = ((je7) ((ne7) obj)).a;
                zu2Var.getClass();
                rf0.j(":call-join-preview?link=".concat(str), l05Var2);
                return jueVar;
            case 25:
                t52 t52VarL = ((aw2) obj2).l();
                t52VarL.getClass();
                Collection collection = (Collection) obj;
                if (collection.isEmpty()) {
                    return Collections.emptyList();
                }
                t52VarL.e();
                ConcurrentHashMap concurrentHashMap = t52VarL.g;
                if (concurrentHashMap.isEmpty()) {
                    return Collections.emptyList();
                }
                ArrayList arrayList2 = new ArrayList(collection.size());
                concurrentHashMap.forEach(new n52((Set) collection, i3, arrayList2));
                return arrayList2;
            case 26:
                t52 t52VarL2 = ((aw2) obj2).l();
                t52VarL2.getClass();
                zb9 zb9Var = (zb9) obj;
                if (zb9Var.i()) {
                    return Collections.emptyList();
                }
                t52VarL2.e();
                ConcurrentHashMap concurrentHashMap2 = t52VarL2.g;
                if (concurrentHashMap2.isEmpty()) {
                    return Collections.emptyList();
                }
                ArrayList arrayList3 = new ArrayList(zb9Var.d);
                concurrentHashMap2.forEach(new n52(zb9Var, b == true ? 1 : 0, arrayList3));
                return arrayList3;
            case 27:
                k77[] k77VarArr9 = ChatsTabWidget.F0;
                qt5 qt5VarO0 = ((ChatsTabWidget) obj2).o0();
                xs7.E(qt5VarO0.a, ((n3a) qt5VarO0.b).a(), null, new lt5(qt5VarO0, ((sz9) obj).a, null), 2);
                return jueVar;
            case 28:
                ((u16) obj2).invoke(Long.valueOf(((lk3) obj).a));
                return jueVar;
            default:
                ArrayList arrayList4 = new ArrayList(((jp3) obj2).a.k());
                ((kn3) ((t97) obj).getValue()).b(arrayList4);
                return arrayList4;
        }
    }

    public /* synthetic */ x2(Bundle bundle, Widget widget, int i) {
        this.a = i;
        this.c = bundle;
        this.b = widget;
    }

    public /* synthetic */ x2(Object obj, int i, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
