package defpackage;

import ru.ok.android.externcalls.sdk.Conversation;
import ru.ok.android.externcalls.sdk.feature.ConversationFeatureManager;
import ru.ok.android.externcalls.sdk.feature.roles.FeatureRoles;

/* loaded from: classes.dex */
public final class ly0 implements ConversationFeatureManager.FeatureListener {
    public final /* synthetic */ py0 a;

    public ly0(py0 py0Var) {
        this.a = py0Var;
    }

    @Override // ru.ok.android.externcalls.sdk.feature.ConversationFeatureManager.FeatureListener
    public final void onFeatureEnabledChanged(e51 e51Var, boolean z) {
        Object value;
        super.onFeatureEnabledChanged(e51Var, z);
        if (e51Var != e51.b) {
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "CallAdminSettingsController", us8.k("Record in call was changed for me to ", z), null);
        }
        grd grdVar = this.a.E0;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, ea.a((ea) value, false, false, false, false, z, false, 111)));
    }

    @Override // ru.ok.android.externcalls.sdk.feature.ConversationFeatureManager.FeatureListener
    public final void onFeatureRolesChanged(e51 e51Var, FeatureRoles featureRoles) {
        Object value;
        super.onFeatureRolesChanged(e51Var, featureRoles);
        if (e51Var != e51.b) {
            return;
        }
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "CallAdminSettingsController", "Record in call was changed for role=" + featureRoles, null);
        }
        boolean z = featureRoles instanceof FeatureRoles.EnabledForAll;
        grd grdVar = this.a.E0;
        do {
            value = grdVar.getValue();
        } while (!grdVar.b(value, ea.a((ea) value, false, false, false, false, z, false, 111)));
        Conversation conversationA = this.a.d().a();
        if (conversationA != null ? conversationA.isMeCreatorOrAdmin() : false) {
            this.a.C0.g(new db(z));
        }
    }
}
