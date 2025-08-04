package ru.ok.messages.location;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.a;
import defpackage.d16;
import defpackage.dm7;
import defpackage.kjd;
import defpackage.r5;
import defpackage.yqb;
import defpackage.zrb;

/* loaded from: classes2.dex */
public class ActLocationMap extends r5 implements d16 {
    public static final /* synthetic */ int Y0 = 0;

    @Override // defpackage.r5
    public final String Z() {
        return null;
    }

    @Override // defpackage.r5
    public final void c0(int i, int i2, Intent intent) {
        a aVarE = P().E("ru.ok.messages.location.FrgLocationMap");
        if (aVarE instanceof FrgLocationMap) {
            ((FrgLocationMap) aVarE).m1(i, i2, intent);
        }
    }

    @Override // defpackage.d16
    public final void d() {
        a aVarE = P().E("ru.ok.messages.location.FrgLocationMap");
        if (aVarE instanceof FrgLocationMap) {
            ((FrgLocationMap) aVarE).d();
        }
    }

    @Override // defpackage.r5, androidx.fragment.app.b, defpackage.e83, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(zrb.act_single_fragment);
        f0(this.R0.L);
        if (bundle != null) {
            return;
        }
        Intent intent = getIntent();
        long longExtra = intent.getLongExtra("ru.ok.tamtam.extra.CHAT_ID", 0L);
        long longExtra2 = intent.getLongExtra("ru.ok.tamtam.extra.MESSAGE_ID", 0L);
        long longExtra3 = intent.getLongExtra("ru.ok.tamtam.extra.CONTACT_ID", 0L);
        dm7 dm7Var = (dm7) intent.getSerializableExtra("ru.ok.tamtam.extra.LOCATION");
        if (dm7Var == null) {
            dm7Var = dm7.Z;
        }
        float floatExtra = intent.getFloatExtra("ru.ok.tamtam.extra.ZOOM", 14.0f);
        boolean booleanExtra = intent.getBooleanExtra("ru.ok.tamtam.extra.LIVE", false);
        long longExtra4 = intent.getLongExtra("ru.ok.tamtam.extra.DATE", 0L);
        long longExtra5 = intent.getLongExtra("map:REQUEST_MESSAGE_ID", 0L);
        boolean booleanExtra2 = intent.getBooleanExtra("ru.ok.tamtam.extra.ACTIVE", false);
        String stringExtra = intent.getStringExtra("ru.ok.tamtam.extra.DEVICE_ID");
        boolean booleanExtra3 = intent.getBooleanExtra("map:DISABLE_LIVE", false);
        boolean booleanExtra4 = intent.getBooleanExtra("map:REGULAR_SENDING", true);
        FrgLocationMap frgLocationMap = new FrgLocationMap();
        Bundle bundle2 = new Bundle();
        bundle2.putLong("ru.ok.tamtam.extra.CHAT_ID", longExtra);
        bundle2.putLong("ru.ok.tamtam.extra.MESSAGE_ID", longExtra2);
        bundle2.putLong("ru.ok.tamtam.extra.CONTACT_ID", longExtra3);
        bundle2.putSerializable("ru.ok.tamtam.extra.LOCATION", dm7Var);
        bundle2.putFloat("ru.ok.tamtam.extra.ZOOM", floatExtra);
        bundle2.putBoolean("ru.ok.tamtam.extra.LIVE", booleanExtra);
        bundle2.putLong("ru.ok.tamtam.extra.DATE", longExtra4);
        bundle2.putLong("ru.ok.tamtam.extra.REQUEST_MESSAGE_ID", longExtra5);
        bundle2.putBoolean("ru.ok.tamtam.extra.ACTIVE", booleanExtra2);
        bundle2.putString("ru.ok.tamtam.extra.DEVICE_ID", stringExtra);
        bundle2.putBoolean("ru.ok.tamtam.extra.DISABLE_LIVE", booleanExtra3);
        bundle2.putBoolean("ru.ok.tamtam.extra.REGULAR_SENDING", booleanExtra4);
        frgLocationMap.Y0(bundle2);
        kjd.c(P(), yqb.act_single_fragment__container, frgLocationMap, "ru.ok.messages.location.FrgLocationMap");
    }

    @Override // defpackage.d16
    public final void u() {
        a aVarE = P().E("ru.ok.messages.location.FrgLocationMap");
        if (aVarE instanceof FrgLocationMap) {
            ((FrgLocationMap) aVarE).getClass();
        }
    }

    @Override // defpackage.d16
    public final void x() {
        a aVarE = P().E("ru.ok.messages.location.FrgLocationMap");
        if (aVarE instanceof FrgLocationMap) {
            ((FrgLocationMap) aVarE).getClass();
        }
    }
}
