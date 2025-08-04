package defpackage;

import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.audio.MicrophoneManager;
import ru.ok.android.externcalls.sdk.feature.ConversationFeatureManager;
import ru.ok.android.externcalls.sdk.feature.roles.FeatureRoles;
import ru.ok.android.externcalls.sdk.media.mute.MediaMuteManager;
import ru.ok.android.externcalls.sdk.media.mute.listener.MediaMuteManagerListener;
import ru.ok.android.externcalls.sdk.video.CameraManager;

/* loaded from: classes.dex */
public final class ky0 implements MediaMuteManagerListener {
    public final /* synthetic */ py0 a;
    public final /* synthetic */ t97 b;
    public final /* synthetic */ t97 c;
    public final /* synthetic */ t97 d;
    public final /* synthetic */ t97 e;

    public ky0(py0 py0Var, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4) {
        this.a = py0Var;
        this.b = t97Var;
        this.c = t97Var2;
        this.d = t97Var3;
        this.e = t97Var4;
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.listener.MediaMuteManagerListener
    public final void onMuteChanged(oc9 oc9Var) {
        boolean zC;
        Object value;
        Object value2;
        boolean z;
        Object value3;
        k88 k88Var = (k88) oc9Var.a.get(j88.b);
        k88 k88Var2 = k88.a;
        if (k88Var != null) {
            py0 py0Var = this.a;
            t97 t97Var = this.b;
            py0Var.getClass();
            boolean z2 = k88Var == k88Var2;
            fn6 fn6Var = udd.e;
            if (fn6Var != null && fn6Var.c()) {
                fn6Var.d(tn7.X, "CallAdminSettingsController", "Video was disabled by admin to " + k88Var, null);
            }
            if (z2) {
                z = false;
            } else {
                CameraManager cameraManagerA = ((d11) t97Var.getValue()).a();
                z = cameraManagerA != null && cameraManagerA.isCameraEnabled();
                CameraManager cameraManagerA2 = ((d11) t97Var.getValue()).a();
                if (cameraManagerA2 != null) {
                    cameraManagerA2.setCameraEnabled(false);
                }
            }
            grd grdVar = py0Var.E0;
            do {
                value3 = grdVar.getValue();
            } while (!grdVar.b(value3, ea.a((ea) value3, false, py0.h(k88Var), false, false, false, false, 125)));
            if (!py0.h(k88Var)) {
                py0Var.C0.g(new ya(true, false));
            } else if (z) {
                py0Var.C0.g(ta.a);
            }
        }
        k88 k88Var3 = (k88) oc9Var.a.get(j88.a);
        if (k88Var3 != null) {
            py0 py0Var2 = this.a;
            t97 t97Var2 = this.c;
            py0Var2.getClass();
            boolean z3 = k88Var3 == k88Var2;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, "CallAdminSettingsController", "Microphone was changed by admin to " + k88Var3, null);
            }
            if (!z3) {
                ((rz0) ((qz0) t97Var2.getValue())).d();
                MicrophoneManager microphoneManagerC = ((rz0) ((qz0) t97Var2.getValue())).c();
                if (microphoneManagerC != null) {
                    microphoneManagerC.setMicEnabled(false);
                }
            }
            grd grdVar2 = py0Var2.E0;
            do {
                value2 = grdVar2.getValue();
            } while (!grdVar2.b(value2, ea.a((ea) value2, false, false, py0.h(k88Var3), false, false, false, 123)));
            Conversation conversationA = py0Var2.d().a();
            if (!(conversationA != null ? conversationA.isMeCreatorOrAdmin() : false)) {
                if (!py0.h(k88Var3)) {
                    py0Var2.C0.g(new ab(true, false));
                } else if (!z3) {
                    py0Var2.C0.g(ua.a);
                }
            }
        }
        k88 k88Var4 = (k88) oc9Var.a.get(j88.c);
        if (k88Var4 != null) {
            py0 py0Var3 = this.a;
            t97 t97Var3 = this.d;
            py0Var3.getClass();
            boolean z4 = k88Var4 == k88Var2;
            fn6 fn6Var3 = udd.e;
            if (fn6Var3 != null && fn6Var3.c()) {
                fn6Var3.d(tn7.X, "CallAdminSettingsController", "Screen sharing was disabled by admin to " + k88Var4, null);
            }
            if (z4) {
                zC = false;
            } else {
                zC = ((nnc) t97Var3.getValue()).c();
                ((nnc) t97Var3.getValue()).b(false);
            }
            grd grdVar3 = py0Var3.E0;
            do {
                value = grdVar3.getValue();
            } while (!grdVar3.b(value, ea.a((ea) value, false, false, false, py0.h(k88Var4), false, false, 119)));
            if (!py0.h(k88Var4) && zC) {
                py0Var3.C0.g(new eb(true, false));
            } else if (zC) {
                py0Var3.C0.g(xa.a);
            }
        }
    }

    @Override // ru.ok.android.externcalls.sdk.media.mute.listener.MediaMuteManagerListener
    public final void onMuteStateInitialized(oc9 oc9Var) {
        Object value;
        boolean zH;
        boolean zH2;
        boolean zH3;
        boolean z;
        boolean zIsMeCreatorOrAdmin;
        boolean zIsWaitingRoomEnabled;
        l88 mediaOptionsForCall$default;
        k88 k88Var;
        l88 mediaOptionsForCall$default2;
        k88 k88Var2;
        l88 mediaOptionsForCall$default3;
        k88 k88Var3;
        py0 py0Var = this.a;
        grd grdVar = py0Var.E0;
        do {
            value = grdVar.getValue();
            ea eaVar = (ea) value;
            MediaMuteManager mediaMuteManagerE = py0Var.e();
            zH = (mediaMuteManagerE == null || (mediaOptionsForCall$default3 = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE, null, 1, null)) == null || (k88Var3 = mediaOptionsForCall$default3.b) == null) ? false : py0.h(k88Var3);
            MediaMuteManager mediaMuteManagerE2 = py0Var.e();
            zH2 = (mediaMuteManagerE2 == null || (mediaOptionsForCall$default2 = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE2, null, 1, null)) == null || (k88Var2 = mediaOptionsForCall$default2.a) == null) ? false : py0.h(k88Var2);
            MediaMuteManager mediaMuteManagerE3 = py0Var.e();
            zH3 = (mediaMuteManagerE3 == null || (mediaOptionsForCall$default = MediaMuteManager.getMediaOptionsForCall$default(mediaMuteManagerE3, null, 1, null)) == null || (k88Var = mediaOptionsForCall$default.c) == null) ? false : py0.h(k88Var);
            ConversationFeatureManager conversationFeatureManagerG = py0Var.g();
            z = (conversationFeatureManagerG != null ? conversationFeatureManagerG.getFeatureRoles(e51.b) : null) instanceof FeatureRoles.EnabledForAll;
            t97 t97Var = this.e;
            Conversation conversationA = ((bt3) t97Var.getValue()).a();
            zIsMeCreatorOrAdmin = conversationA != null ? conversationA.isMeCreatorOrAdmin() : false;
            Conversation conversationA2 = ((bt3) t97Var.getValue()).a();
            zIsWaitingRoomEnabled = conversationA2 != null ? conversationA2.isWaitingRoomEnabled() : false;
            eaVar.getClass();
        } while (!grdVar.b(value, new ea(zIsMeCreatorOrAdmin, zH, zH2, zH3, z, false, zIsWaitingRoomEnabled)));
    }
}
