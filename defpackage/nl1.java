package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.RippleDrawable;
import androidx.work.WorkRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import one.me.calls.ui.ui.call.panels.CallTopPanelWidget;
import one.me.chats.picker.contacts.ContactsPickerScreen;
import one.me.chats.tab.ChatsTabWidget;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.dialogs.share.media.ChatMediaDownloadBottomSheet;
import one.me.profile.screens.changeowner.ChangeOwnerScreen;
import one.me.profile.screens.media.ChatMediaListWidget;
import one.me.sdk.contextmenu.bottomsheet.ContextMenuBottomSheet;
import one.me.sdk.contextmenu.popup.ContextMenuPopupWindow;
import one.me.sdk.richvector.internal.element.ClipPathElement;
import org.apache.http.util.LangUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.participant.collection.ParticipantStore;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class nl1 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ nl1(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.s16
    public final Object invoke() {
        int i;
        Set setN;
        wd3 wd3Var;
        JSONArray jSONArrayOptJSONArray;
        int i2 = 2;
        JSONObject jSONObject = null;
        jSONObject = null;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = CallTopPanelWidget.o;
                return new ml1((aj1) ((CallTopPanelWidget) this.b).a.getValue());
            case 1:
                s16 s16Var = ((gm1) this.b).k1;
                if (s16Var != null) {
                    return (f5f) s16Var.invoke();
                }
                return null;
            case 2:
                return new b(23, (an1) this.b);
            case 3:
                ync yncVar = (ync) ((tz0) this.b).b;
                return Integer.valueOf((yncVar.f || yncVar.e) ? 4 : 6);
            case 4:
                k77[] k77VarArr2 = ChangeOwnerScreen.y0;
                long jL0 = ((ChangeOwnerScreen) this.b).l0();
                i6b i6bVar = i6b.a;
                return new e02(jL0, i6bVar.c(), i6bVar.e(), i6bVar.b(), i6bVar.f());
            case 5:
                return Boolean.valueOf(((kb5) ((jb5) ((o22) this.b).g.getValue())).s());
            case 6:
                k77[] k77VarArr3 = ChatMediaDownloadBottomSheet.I0;
                d00 d00Var = new d00();
                d00Var.c = a24.X(52 * dh4.c().getDisplayMetrics().density);
                d00Var.b = true;
                d00Var.invalidateSelf();
                ChatMediaDownloadBottomSheet chatMediaDownloadBottomSheet = (ChatMediaDownloadBottomSheet) this.b;
                pda pdaVarG = chatMediaDownloadBottomSheet.H0;
                if (pdaVarG == null) {
                    pdaVarG = km4.y0.n(chatMediaDownloadBottomSheet.getContext()).g();
                }
                d00Var.b(pdaVarG.getIcon().f);
                d00Var.e = true;
                d00Var.invalidateSelf();
                return d00Var;
            case 7:
                k77[] k77VarArr4 = ChatMediaListWidget.w0;
                ChatMediaListWidget chatMediaListWidget = (ChatMediaListWidget) this.b;
                bc2 bc2Var = new bc2(chatMediaListWidget.getContext());
                bc2Var.setTitle(l8a.q0);
                int iOrdinal = chatMediaListWidget.n0().ordinal();
                if (iOrdinal == 0) {
                    i = l9a.w;
                } else if (iOrdinal == 1) {
                    i = l9a.h;
                } else if (iOrdinal == 2) {
                    i = l9a.v;
                } else {
                    if (iOrdinal != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i = l9a.x;
                }
                bc2Var.setIcon(i);
                return bc2Var;
            case 8:
                int iOrdinal2 = ((gf2) this.b).c.ordinal();
                if (iOrdinal2 == 0) {
                    setN = z3d.N(j10.c, j10.o);
                } else if (iOrdinal2 == 1) {
                    setN = Collections.singleton(j10.y0);
                } else if (iOrdinal2 == 2) {
                    setN = Collections.singleton(j10.Z);
                } else {
                    if (iOrdinal2 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    setN = Collections.singleton(j10.X);
                }
                ArrayList arrayList = new ArrayList(q23.H(setN, 10));
                Iterator it = setN.iterator();
                while (it.hasNext()) {
                    arrayList.add(((j10) it.next()).toString());
                }
                return o23.q0(arrayList);
            case 9:
                return Boolean.valueOf(((mi2) this.b) == mi2.DEFAULT);
            case 10:
                km4.y0.r((fk2) this.b);
                return -16745729;
            case 11:
                fo2 fo2Var = (fo2) this.b;
                int i3 = zp4.o;
                vqc vqcVar = (vqc) fo2Var.b;
                vqcVar.getClass();
                int iO = (int) vqcVar.o(PmsKey.f111subscriptiontimeoutseconds, 60);
                long jP = mt0.P(iO != 0 ? iO : 60, eq4.SECONDS);
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, "fo2", "#" + fo2Var.a + " timeout = " + zp4.j(jP), null);
                }
                return new zp4(jP);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                t52 t52VarL = ((aw2) this.b).l();
                t52VarL.e();
                Long l = (Long) t52VarL.e0("getMaxLastEventTime", new e52(t52VarL, i2));
                l.longValue();
                return l;
            case 13:
                k77[] k77VarArr5 = ChatsTabWidget.F0;
                ((ChatsTabWidget) this.b).l0().requestDisallowInterceptTouchEvent(false);
                return jue.a;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                k77[] k77VarArr6 = ChatsTabWidget.F0;
                zu2.c.P1().b(":settings/folder/edit?id=".concat(((sz9) this.b).a), null);
                return jue.a;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return ClipPathElement.path_delegate$lambda$0((ClipPathElement) this.b);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                vce vceVar = vce.a;
                k33 k33Var = (k33) this.b;
                return ju7.R(new wia(vceVar, Integer.valueOf(k33Var.a)), new wia(vce.b, Integer.valueOf(k33Var.b)), new wia(vce.c, Integer.valueOf(k33Var.c)), new wia(vce.o, Integer.valueOf(k33Var.e)), new wia(vce.X, Integer.valueOf(k33Var.f)), new wia(vce.Y, Integer.valueOf(k33Var.h)), new wia(vce.Z, Integer.valueOf(k33Var.j)), new wia(vce.w0, Integer.valueOf(k33Var.k)), new wia(vce.x0, Integer.valueOf(k33Var.l)), new wia(vce.y0, Integer.valueOf(k33Var.m)), new wia(vce.z0, Integer.valueOf(k33Var.n)), new wia(vce.A0, Integer.valueOf(k33Var.o)), new wia(vce.B0, Integer.valueOf(k33Var.p)), new wia(vce.C0, Integer.valueOf(k33Var.q)), new wia(vce.D0, Integer.valueOf(k33Var.r)), new wia(vce.E0, Integer.valueOf(k33Var.s)), new wia(vce.F0, Integer.valueOf(k33Var.t)), new wia(vce.G0, Integer.valueOf(k33Var.u)), new wia(vce.H0, Integer.valueOf(k33Var.v)), new wia(vce.I0, Integer.valueOf(k33Var.w)), new wia(vce.J0, Integer.valueOf(k33Var.x)), new wia(vce.K0, Integer.valueOf(k33Var.y)), new wia(vce.L0, Integer.valueOf(k33Var.z)), new wia(vce.M0, Integer.valueOf(k33Var.A)), new wia(vce.N0, Integer.valueOf(k33Var.B)), new wia(vce.O0, Integer.valueOf(k33Var.C)), new wia(vce.P0, Integer.valueOf(k33Var.D)), new wia(vce.Q0, Integer.valueOf(k33Var.E)), new wia(vce.R0, Integer.valueOf(k33Var.F)), new wia(vce.S0, Integer.valueOf(k33Var.G)), new wia(vce.T0, Integer.valueOf(k33Var.H)), new wia(vce.U0, Integer.valueOf(k33Var.I)), new wia(vce.V0, Integer.valueOf(k33Var.J)), new wia(vce.W0, Integer.valueOf(k33Var.K)), new wia(vce.X0, k33Var.L), new wia(vce.Y0, k33Var.M), new wia(vce.Z0, k33Var.N), new wia(vce.a1, k33Var.O), new wia(vce.b1, k33Var.P), new wia(vce.c1, Integer.valueOf(k33Var.Q)), new wia(vce.d1, Integer.valueOf(k33Var.R)), new wia(vce.e1, Integer.valueOf(k33Var.S)));
            case LangUtils.HASH_SEED /* 17 */:
                return Integer.valueOf(Integer.parseInt(((cd3) this.b).b));
            case 18:
                yd3 yd3Var = (yd3) this.b;
                vqc vqcVar2 = (vqc) ((xzc) yd3Var.a);
                vqcVar2.getClass();
                String string = vqcVar2.g.getString(PmsKey.f23conntimeouts.name(), null);
                if (string != null) {
                    try {
                        jSONObject = new JSONObject(string);
                    } catch (JSONException unused) {
                    }
                }
                r7e r7eVar = (r7e) yd3Var.e;
                if (jSONObject == null) {
                    return (Map) r7eVar.getValue();
                }
                EnumMap enumMap = new EnumMap((Map) r7eVar.getValue());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Integer numG = o0e.G(next);
                    if (numG != null && (wd3Var = (wd3) o23.Y(numG.intValue(), wd3.w0)) != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(next)) != null && jSONArrayOptJSONArray.length() != 0) {
                        int length = jSONArrayOptJSONArray.length();
                        long[] jArr = new long[length];
                        for (int i4 = 0; i4 < length; i4++) {
                            jArr[i4] = jSONArrayOptJSONArray.optLong(i4, WorkRequest.MIN_BACKOFF_MILLIS);
                        }
                        enumMap.put((EnumMap) wd3Var, (wd3) jArr);
                    }
                }
                return enumMap;
            case 19:
                return new RippleDrawable(ColorStateList.valueOf(km4.y0.r((kh3) this.b).c().a.f), null, new ColorDrawable(-1));
            case 20:
                return n1g.a((ju3) ((wk3) this.b).k.getValue());
            case 21:
                return hm3.d((hm3) this.b);
            case 22:
                km4.y0.r((an3) this.b);
                return -16745729;
            case 23:
                k77[] k77VarArr7 = ContactsPickerScreen.z0;
                int i5 = e87.a;
                if (e87.b(e87.c)) {
                    bm3.p((ContactsPickerScreen) this.b);
                }
                return jue.a;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                ap3 ap3Var = (ap3) this.b;
                di3 di3Var = ap3Var.a;
                tf3 tf3VarI = di3Var.i(((j2b) di3Var.h).a.s(), false);
                return tf3VarI == null ? ap3Var.a(((Number) ap3Var.b.getValue()).longValue()) : tf3VarI;
            case 25:
                grd grdVarA = hrd.a(null);
                fp3 fp3Var = (fp3) this.b;
                ez3.N(new ck5(ez3.x(grdVarA, 200L), new hp0(2, fp3Var, fp3.class, "startSearch", "startSearch(Ljava/lang/String;)V", 4, 14), 5), fp3Var.a);
                return grdVarA;
            case 26:
                k77[] k77VarArr8 = ContextMenuBottomSheet.K0;
                ContextMenuBottomSheet contextMenuBottomSheet = (ContextMenuBottomSheet) this.b;
                contextMenuBottomSheet.getClass();
                k77[] k77VarArr9 = ContextMenuBottomSheet.K0;
                k77 k77Var = k77VarArr9[6];
                jr jrVar = contextMenuBottomSheet.I0;
                if (!((Boolean) jrVar.a(contextMenuBottomSheet)).booleanValue()) {
                    k77 k77Var2 = k77VarArr9[6];
                    jrVar.b(contextMenuBottomSheet, Boolean.TRUE);
                    rr3 targetController = contextMenuBottomSheet.getTargetController();
                    tq3 tq3Var = targetController instanceof tq3 ? (tq3) targetController : null;
                    if (tq3Var != null) {
                        tq3Var.onDismiss();
                    }
                }
                return jue.a;
            case 27:
                k77[] k77VarArr10 = ContextMenuPopupWindow.y0;
                ContextMenuPopupWindow contextMenuPopupWindow = (ContextMenuPopupWindow) this.b;
                contextMenuPopupWindow.getClass();
                k77[] k77VarArr11 = ContextMenuPopupWindow.y0;
                k77 k77Var3 = k77VarArr11[6];
                jr jrVar2 = contextMenuPopupWindow.Z;
                if (!((Boolean) jrVar2.a(contextMenuPopupWindow)).booleanValue()) {
                    k77 k77Var4 = k77VarArr11[6];
                    jrVar2.b(contextMenuPopupWindow, Boolean.TRUE);
                    rr3 targetController2 = contextMenuPopupWindow.getTargetController();
                    tq3 tq3Var2 = targetController2 instanceof tq3 ? (tq3) targetController2 : null;
                    if (tq3Var2 != null) {
                        tq3Var2.onDismiss();
                    }
                }
                return jue.a;
            case 28:
                return ((ParticipantStore) this.b).getActiveRoomId();
            default:
                return ((nj4) this.b).get();
        }
    }
}
