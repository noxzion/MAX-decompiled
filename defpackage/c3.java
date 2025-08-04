package defpackage;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import one.me.android.externalcallback.ExternalCallbackWidget;
import one.me.calllist.ui.callinfo.CallLinkInfoScreen;
import one.me.calls.ui.ui.call.CallScreen;
import one.me.chats.picker.AbstractPickerScreen;
import one.me.chats.picker.contacts.PickerContactsListWidget;
import one.me.chatscreen.ChatScreen;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.contactlist.ContactListWidget;
import one.me.devmenu.logsviewer.LogsViewerScreen;
import one.me.login.inputphone.InputPhoneScreen;
import one.me.messages.list.ui.contextmenu.MessageContextMenuBottomSheet;
import one.me.profile.ProfileScreen;
import one.me.profileedit.screens.changelink.ProfileChangeLinkScreen;
import one.me.sdk.bottomsheet.BaseBottomSheetWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;
import one.me.sdk.messagewrite.recordcontrols.RecordControlsWidget;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class c3 extends l5e implements k26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Object Y;
    public /* synthetic */ Object Z;
    public final /* synthetic */ Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c3(Object obj, Object obj2, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.Z = obj;
        this.w0 = obj2;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.X) {
            case 0:
                c3 c3Var = new c3((AbstractPickerScreen) this.w0, (Continuation) obj3, 0);
                c3Var.Y = (Map) obj;
                c3Var.Z = (Map) obj2;
                return c3Var.o(jue.a);
            case 1:
                c3 c3Var2 = new c3((cc) this.w0, (Continuation) obj3, 1);
                c3Var2.Y = (List) obj;
                c3Var2.Z = (List) obj2;
                return c3Var2.o(jue.a);
            case 2:
                c3 c3Var3 = new c3((BaseBottomSheetWidget) this.w0, (Continuation) obj3, 2);
                c3Var3.Y = (z0b) obj;
                c3Var3.Z = (pda) obj2;
                jue jueVar = jue.a;
                c3Var3.o(jueVar);
                return jueVar;
            case 3:
                c3 c3Var4 = new c3((CallLinkInfoScreen) this.w0, (Continuation) obj3, 3);
                c3Var4.Y = (CoordinatorLayout) obj;
                c3Var4.Z = (pda) obj2;
                jue jueVar2 = jue.a;
                c3Var4.o(jueVar2);
                return jueVar2;
            case 4:
                c3 c3Var5 = new c3((CallScreen) this.w0, (Continuation) obj3, 4);
                c3Var5.Y = (raf) obj;
                c3Var5.Z = (List) obj2;
                jue jueVar3 = jue.a;
                c3Var5.o(jueVar3);
                return jueVar3;
            case 5:
                c3 c3Var6 = new c3((aj1) this.w0, (Continuation) obj3, 5);
                c3Var6.Y = (lm1) obj;
                c3Var6.Z = (u81) obj2;
                return c3Var6.o(jue.a);
            case 6:
                c3 c3Var7 = new c3((ChatScreen) this.w0, (Continuation) obj3, 6);
                c3Var7.Y = (yrc) obj;
                c3Var7.Z = (un2) obj2;
                return c3Var7.o(jue.a);
            case 7:
                c3 c3Var8 = new c3((fu2) this.w0, (Continuation) obj3, 7);
                c3Var8.Y = (hq2) obj;
                c3Var8.Z = (mte) obj2;
                return c3Var8.o(jue.a);
            case 8:
                c3 c3Var9 = new c3((ryd) this.Z, (ryd) this.w0, (Continuation) obj3, 8);
                c3Var9.Y = (RecyclerView) obj;
                jue jueVar4 = jue.a;
                c3Var9.o(jueVar4);
                return jueVar4;
            case 9:
                c3 c3Var10 = new c3((ContactListWidget) this.w0, (Continuation) obj3, 9);
                c3Var10.Y = (bk3) obj;
                c3Var10.Z = (List) obj2;
                jue jueVar5 = jue.a;
                c3Var10.o(jueVar5);
                return jueVar5;
            case 10:
                c3 c3Var11 = new c3((pq3) this.Z, (ImageView) this.w0, (Continuation) obj3, 10);
                c3Var11.Y = (FrameLayout) obj;
                jue jueVar6 = jue.a;
                c3Var11.o(jueVar6);
                return jueVar6;
            case 11:
                c3 c3Var12 = new c3((ExternalCallbackWidget) this.w0, (Continuation) obj3, 11);
                c3Var12.Y = (TextView) obj;
                c3Var12.Z = (pda) obj2;
                jue jueVar7 = jue.a;
                c3Var12.o(jueVar7);
                return jueVar7;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                c3 c3Var13 = new c3((qt5) this.w0, (Continuation) obj3, 12);
                c3Var13.Y = (List) obj;
                c3Var13.Z = (bs5) obj2;
                return c3Var13.o(jue.a);
            case 13:
                c3 c3Var14 = new c3((InputPhoneScreen) this.w0, (Continuation) obj3, 13);
                c3Var14.Y = (TextView) obj;
                c3Var14.Z = (pda) obj2;
                jue jueVar8 = jue.a;
                c3Var14.o(jueVar8);
                return jueVar8;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                c3 c3Var15 = new c3((Drawable) this.w0, (Continuation) obj3, 14);
                c3Var15.Y = (TextView) obj;
                c3Var15.Z = (pda) obj2;
                jue jueVar9 = jue.a;
                c3Var15.o(jueVar9);
                return jueVar9;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                c3 c3Var16 = new c3((EndlessRecyclerView2) this.Z, (LogsViewerScreen) this.w0, (Continuation) obj3, 15);
                c3Var16.Y = (List) obj2;
                jue jueVar10 = jue.a;
                c3Var16.o(jueVar10);
                return jueVar10;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                c3 c3Var17 = new c3((Drawable) this.Z, (AppCompatTextView) this.w0, (Continuation) obj3, 16);
                c3Var17.Y = (pda) obj2;
                jue jueVar11 = jue.a;
                c3Var17.o(jueVar11);
                return jueVar11;
            case LangUtils.HASH_SEED /* 17 */:
                c3 c3Var18 = new c3((AppCompatTextView) this.Z, (AppCompatTextView) this.w0, (Continuation) obj3, 17);
                c3Var18.Y = (pda) obj2;
                jue jueVar12 = jue.a;
                c3Var18.o(jueVar12);
                return jueVar12;
            case 18:
                c3 c3Var19 = new c3((MessageContextMenuBottomSheet) this.w0, (Continuation) obj3, 18);
                c3Var19.Y = (FrameLayout) obj;
                c3Var19.Z = (pda) obj2;
                jue jueVar13 = jue.a;
                c3Var19.o(jueVar13);
                return jueVar13;
            case 19:
                c3 c3Var20 = new c3((zz8) this.w0, (Continuation) obj3, 19);
                c3Var20.Y = (i22) obj;
                c3Var20.Z = (tw8) obj2;
                return c3Var20.o(jue.a);
            case 20:
                c3 c3Var21 = new c3((mna) this.w0, (Continuation) obj3, 20);
                c3Var21.Y = (nna) obj;
                c3Var21.Z = (nna) obj2;
                jue jueVar14 = jue.a;
                c3Var21.o(jueVar14);
                return jueVar14;
            case 21:
                c3 c3Var22 = new c3((ksa) this.w0, (Continuation) obj3, 21);
                c3Var22.Y = (hq2) obj;
                c3Var22.Z = (List) obj2;
                return c3Var22.o(jue.a);
            case 22:
                c3 c3Var23 = new c3((bta) this.w0, (Continuation) obj3, 22);
                c3Var23.Y = (List) obj;
                c3Var23.Z = (bs5) obj2;
                return c3Var23.o(jue.a);
            case 23:
                c3 c3Var24 = new c3((ata) this.w0, (Continuation) obj3, 23);
                c3Var24.Y = (List) obj;
                c3Var24.Z = (bs5) obj2;
                return c3Var24.o(jue.a);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                c3 c3Var25 = new c3((PickerContactsListWidget) this.w0, (Continuation) obj3, 24);
                c3Var25.Y = (List) obj;
                c3Var25.Z = (List) obj2;
                jue jueVar15 = jue.a;
                c3Var25.o(jueVar15);
                return jueVar15;
            case 25:
                c3 c3Var26 = new c3((ProfileChangeLinkScreen) this.w0, (Continuation) obj3, 25);
                c3Var26.Y = (ViewGroup) obj;
                c3Var26.Z = (pda) obj2;
                jue jueVar16 = jue.a;
                c3Var26.o(jueVar16);
                return jueVar16;
            case 26:
                c3 c3Var27 = new c3((q7b) this.w0, (Continuation) obj3, 26);
                c3Var27.Y = (i22) obj;
                c3Var27.Z = (tf3) obj2;
                return c3Var27.o(jue.a);
            case 27:
                c3 c3Var28 = new c3((ProfileScreen) this.w0, (Continuation) obj3, 27);
                c3Var28.Y = (View) obj;
                c3Var28.Z = (pda) obj2;
                jue jueVar17 = jue.a;
                c3Var28.o(jueVar17);
                return jueVar17;
            case 28:
                c3 c3Var29 = new c3((RecordControlsWidget) this.w0, (Continuation) obj3, 28);
                c3Var29.Y = (TextView) obj;
                c3Var29.Z = (pda) obj2;
                jue jueVar18 = jue.a;
                c3Var29.o(jueVar18);
                return jueVar18;
            default:
                c3 c3Var30 = new c3((h5c) this.w0, (Continuation) obj3, 29);
                c3Var30.Y = (yh1) obj;
                c3Var30.Z = (Long) obj2;
                return c3Var30.o(jue.a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x036d A[LOOP:5: B:118:0x0367->B:120:0x036d, LOOP_END] */
    @Override // defpackage.bh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object o(java.lang.Object r35) {
        /*
            Method dump skipped, instructions count: 2486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.c3.o(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c3(Object obj, Continuation continuation, int i) {
        super(3, continuation);
        this.X = i;
        this.w0 = obj;
    }
}
