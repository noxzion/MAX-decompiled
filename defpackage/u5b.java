package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.media.AudioManager;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import one.me.calls.ui.bottomsheet.record.StartRecordBottomSheet;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.messages.list.loader.MessageModel;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;
import one.me.profileedit.screens.adminpermissions.ProfileEditAdminPermissionsWidget;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.settings.SettingsListScreen;
import one.me.startconversation.StartConversationScreen;
import one.me.stickerspreview.set.StickerSetBottomSheet;
import org.apache.http.util.LangUtils;
import org.webrtc.MediaStreamTrack;
import org.webrtc.PeerConnectionFactory;
import ru.ok.onechat.reactions.ReactionsViewModel;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.messages.scheduled.ScheduledSendPickerViewModel;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class u5b implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ u5b(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        MessageContextMenuBottomSheet messageContextMenuBottomSheet;
        rzb rzbVar;
        t0b callback;
        String strValueOf;
        int i = 8;
        int i2 = 5;
        s59 s59Var = km4.y0;
        jue jueVar = jue.a;
        int iC = 0;
        Object obj = this.b;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = ProfileChangeLinkScreen.z0;
                ProfileChangeLinkScreen profileChangeLinkScreen = (ProfileChangeLinkScreen) obj;
                profileChangeLinkScreen.getClass();
                k77 k77Var = ProfileChangeLinkScreen.z0[1];
                int iOrdinal = ((d8b) profileChangeLinkScreen.b.a(profileChangeLinkScreen)).ordinal();
                if (iOrdinal == 0 || iOrdinal == 1) {
                    return mnc.CHAT_LINK_EDITING;
                }
                if (iOrdinal == 2) {
                    return mnc.SETTINGS_SHORTNAME_CHANGE;
                }
                throw new NoWhenBranchMatchedException();
            case 1:
                q7b q7bVarN0 = ((ProfileEditAdminPermissionsWidget) ((w6b) ((mr5) obj).Y)).n0();
                q7bVarN0.getClass();
                int i3 = i8a.Z0;
                tf3 tf3VarT = q7bVarN0.t();
                String strD = tf3VarT != null ? tf3VarT.d() : null;
                if (strD == null) {
                    strD = "";
                }
                taf.o(q7bVarN0.F0, new t6b(new jge(i3, cs.g0(new Object[]{strD})), null, p23.B(new kc3(f8a.K, new hge(i8a.Y0), 1, false), new kc3(f8a.J, new hge(i8a.X0), 2, false))));
                return jueVar;
            case 2:
                return new AtomicReference(((lqc) ((f03) ((ijb) obj).a.getValue())).g.getString("app.pushProxyList", null));
            case 3:
                float[] fArr = new float[8];
                for (int i4 = 0; i4 < 8; i4++) {
                    fArr[i4] = dh4.c().getDisplayMetrics().density * 4.0f;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, null, null));
                flb flbVar = (flb) obj;
                js.D(shapeDrawable, s59Var.r(flbVar).b().d);
                int i5 = phc.h1;
                yn6 icon = s59Var.r(flbVar).getIcon();
                Drawable drawableB = gq3.b(flbVar.getContext(), i5);
                js.D(drawableB, icon.b);
                LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{shapeDrawable, drawableB});
                int iX = a24.X(40 * dh4.c().getDisplayMetrics().density);
                layerDrawable.setLayerSize(0, iX, iX);
                int iX2 = a24.X(24 * dh4.c().getDisplayMetrics().density);
                layerDrawable.setLayerSize(1, iX2, iX2);
                int i6 = (iX / 2) - (iX2 / 2);
                layerDrawable.setLayerInset(1, i6, i6, 0, 0);
                return layerDrawable;
            case 4:
                ((s16) ((twd) obj).w0).invoke();
                return jueVar;
            case 5:
                qzb qzbVar = ((rzb) obj).b;
                if (qzbVar != null && (rzbVar = (messageContextMenuBottomSheet = (MessageContextMenuBottomSheet) qzbVar).T0) != null) {
                    ReactionsViewModel reactionsViewModelQ = ((k0c) messageContextMenuBottomSheet.U0.getValue()).q();
                    MessageModel messageModelB0 = messageContextMenuBottomSheet.B0();
                    lg7 lg7VarJ = reactionsViewModelQ.j(messageModelB0 != null ? messageModelB0.E0 : null, false);
                    int measuredHeight = messageContextMenuBottomSheet.requireView().getMeasuredHeight();
                    z0b z0bVar = messageContextMenuBottomSheet.a;
                    if (z0bVar != null && (callback = z0bVar.getCallback()) != null) {
                        iC = callback.c();
                    }
                    rzbVar.a(lg7VarJ, (measuredHeight - iC) - messageContextMenuBottomSheet.c1);
                    RecyclerView recyclerView = rzbVar.d;
                    lp.K(recyclerView, ie6.KEYBOARD_TAP);
                    afa.a(recyclerView, new vp6(14, recyclerView, messageContextMenuBottomSheet));
                }
                return jueVar;
            case 6:
                xv8 xv8Var = xv8.a;
                bv2 bv2Var = (bv2) xv8Var.getAccessor().c(bv2.class);
                r7e r7eVar = new r7e(new k6b(18));
                xzc xzcVar = (xzc) xv8Var.getAccessor().c(xzc.class);
                tt0 tt0Var = (tt0) xv8Var.getAccessor().c(tt0.class);
                hzb hzbVar = (hzb) xv8Var.getAccessor().c(hzb.class);
                r7e r7eVarD = xv8Var.getAccessor().d(n64.class);
                r7e r7eVarD2 = xv8Var.getAccessor().d(pk.class);
                r7e r7eVarD3 = xv8Var.getAccessor().d(rv1.class);
                r7e r7eVarD4 = xv8Var.getAccessor().d(sxc.class);
                r7e r7eVarD5 = xv8Var.getAccessor().d(mce.class);
                r7e r7eVarD6 = xv8Var.getAccessor().d(n86.class);
                xv8Var.getAccessor().d(lu7.class);
                return new ReactionsViewModel(((k0c) obj).b, bv2Var, xzcVar, tt0Var, hzbVar, r7eVar, r7eVarD, r7eVarD2, r7eVarD3, r7eVarD4, r7eVarD5, r7eVarD6, xv8Var.getAccessor().d(zr8.class), xv8Var.getAccessor().d(gj.class));
            case 7:
                return (AudioManager) ((Context) ((y3c) obj).w0.getValue()).getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            case 8:
                return ((OneMeRoomDatabase) ((bec) ((ydc) obj).b).m()).x();
            case 9:
                bec becVar = (bec) obj;
                zdc zdcVarW = ez3.w(becVar.a, becVar.c, becVar.b);
                c9a c9aVar = (c9a) becVar;
                zdcVarW.a((x39[]) Arrays.copyOf(new x39[]{new z39(c9aVar.Z, c9aVar.w0), new y39(4, i2, 9), new y39(7, i, 10)}, 3));
                x4a x4aVar = becVar.o;
                zdcVarW.g = x4aVar.a();
                zdcVarW.h = x4aVar.b();
                Object[] objArr = becVar.X;
                int length = objArr.length;
                while (iC < length) {
                    zdcVarW.e.add(objArr[iC]);
                    iC++;
                }
                zdcVarW.d.add(new cz2(1));
                return zdcVarW.b();
            case 10:
                return ((OneMeRoomDatabase) ((nec) obj).a.m()).F();
            case 11:
                return ((OneMeRoomDatabase) ((oec) obj).a.m()).J();
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return ((OneMeRoomDatabase) ((zec) obj).b.m()).P();
            case 13:
                return ((OneMeRoomDatabase) ((bec) ((afc) obj).a).m()).R();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return ((OneMeRoomDatabase) ((bfc) obj).a.m()).S();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return dgc.w((dgc) obj);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                k77[] k77VarArr2 = ScheduledSendPickerViewModel.p;
                String string = ((Application) obj).getString(whc.u);
                if (string.length() > 0) {
                    StringBuilder sb = new StringBuilder();
                    char cCharAt = string.charAt(0);
                    if (Character.isLowerCase(cCharAt)) {
                        strValueOf = String.valueOf(cCharAt).toUpperCase(Locale.getDefault());
                        if (strValueOf.length() > 1) {
                            if (cCharAt != 329) {
                                strValueOf = strValueOf.charAt(0) + strValueOf.substring(1).toLowerCase(Locale.ROOT);
                            }
                        } else if (strValueOf.equals(String.valueOf(cCharAt).toUpperCase(Locale.ROOT))) {
                            strValueOf = String.valueOf(Character.toTitleCase(cCharAt));
                        }
                    } else {
                        strValueOf = String.valueOf(cCharAt);
                    }
                    sb.append((Object) strValueOf);
                    sb.append(string.substring(1));
                    string = sb.toString();
                }
                return new x76(string);
            case LangUtils.HASH_SEED /* 17 */:
                x76 x76Var = (x76) ((ScheduledSendPickerViewModel) obj).g.getValue();
                Calendar calendar = Calendar.getInstance();
                Locale locale = Locale.getDefault();
                x76Var.getClass();
                v04 v04Var = new v04(calendar.get(5), calendar.get(2), calendar.get(1), 0L, x76Var.a);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("d MMMM", locale);
                ArrayList arrayList = new ArrayList(366);
                arrayList.add(v04Var);
                while (true) {
                    calendar.add(5, 1);
                    long size = arrayList.size();
                    int i7 = calendar.get(1);
                    int i8 = calendar.get(5);
                    int i9 = calendar.get(2);
                    v04 v04Var2 = new v04(i8, i9, i7, size, simpleDateFormat.format(calendar.getTime()));
                    if (i8 == v04Var.b && i9 == v04Var.c) {
                        return arrayList;
                    }
                    arrayList.add(v04Var2);
                }
                break;
            case 18:
                return (yq4) ((o4a) ((wxc) obj).e.getValue()).a.getValue();
            case 19:
                xxc xxcVar = new xxc(((zxc) obj).a.getContext());
                xxcVar.setId(a7a.O);
                xxcVar.setWillNotDraw(false);
                return xxcVar;
            case 20:
                uyc uycVar = (uyc) obj;
                return Integer.valueOf(vx3.x(uycVar, uycVar.k));
            case 21:
                k77[] k77VarArr3 = SettingsListScreen.D0;
                return new hba((SettingsListScreen) obj);
            case 22:
                eid eidVar = (eid) obj;
                return new k7f(eidVar.a, eidVar.b, eidVar.c, eidVar.d, eidVar.e);
            case 23:
                k77[] k77VarArr4 = StartConversationScreen.L0;
                k77 k77Var2 = k77VarArr4[0];
                StartConversationScreen startConversationScreen = (StartConversationScreen) obj;
                if (((Boolean) startConversationScreen.c.a(startConversationScreen)).booleanValue()) {
                    ((RecyclerView) startConversationScreen.x0.T0(startConversationScreen, k77VarArr4[3])).x0(0);
                    k77 k77Var3 = k77VarArr4[0];
                    startConversationScreen.c.b(startConversationScreen, Boolean.FALSE);
                }
                return jueVar;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return gq3.b(((jqd) obj).getContext(), phc.U1);
            case 25:
                return new mqd((aj1) ((StartRecordBottomSheet) obj).C0.getValue());
            case 26:
                return (mnc) obj;
            case 27:
                lu7 lu7Var = on8.y;
                pda pdaVarR = s59Var.r((itd) obj);
                lu7Var.getClass();
                return lu7.g(pdaVarR);
            case 28:
                k77[] k77VarArr5 = StickerSetBottomSheet.E0;
                a9a a9aVar = new a9a(((StickerSetBottomSheet) obj).getContext());
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 1;
                a9aVar.setLayoutParams(layoutParams);
                a9aVar.setAppearance(s8a.a);
                a9aVar.setSize(v8a.a);
                return a9aVar;
            default:
                kyd kydVar = (kyd) obj;
                return new w99(kydVar.a, kydVar.X, new bk(19, kydVar));
        }
    }
}
