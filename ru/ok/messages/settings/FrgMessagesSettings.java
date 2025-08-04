package ru.ok.messages.settings;

import android.content.res.Resources;
import defpackage.cic;
import defpackage.e4d;
import defpackage.fja;
import defpackage.g16;
import defpackage.i03;
import defpackage.k93;
import defpackage.kp;
import defpackage.n3a;
import defpackage.o2a;
import defpackage.pae;
import defpackage.r1g;
import defpackage.sk9;
import defpackage.vl;
import defpackage.vqc;
import defpackage.xs7;
import defpackage.yqb;
import defpackage.yzc;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import ru.ok.tamtam.android.prefs.PmsKey;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lru/ok/messages/settings/FrgMessagesSettings;", "Lru/ok/messages/settings/FrgBaseSettings;", "<init>", "()V", "tamtam-app_release"}, k = 1, mv = {2, 0, 0})
/* loaded from: classes2.dex */
public final class FrgMessagesSettings extends FrgBaseSettings {
    @Override // ru.ok.messages.views.fragments.base.FrgBase
    public final String g1() {
        return "SETTINGS_MESSAGES";
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final ArrayList s1() {
        String str;
        kp kpVar = ((o2a) ((k93) this.t1.b)).n().c;
        ArrayList arrayList = new ArrayList();
        e4d e4dVar = new e4d(yqb.setting_message_send_by_enter, i0(cic.A1), null, null, Boolean.valueOf(kpVar.g.getBoolean("app.messages.send.by.enter", false)), 2);
        e4dVar.Z = true;
        arrayList.add(e4dVar);
        yzc yzcVar = ((o2a) ((k93) this.t1.b)).n().b;
        yzcVar.getClass();
        List listR = yzcVar.r(PmsKey.f5audiotranscriptionlocales, vqc.o);
        i03 i03Var = ((o2a) ((k93) this.t1.b)).n().a;
        int i = fja.d;
        String strQ = i03Var.q();
        if (r1g.p(strQ)) {
            strQ = Resources.getSystem().getConfiguration().getLocales().get(0).getLanguage();
        }
        Locale locale = Locale.ROOT;
        if (listR.contains(strQ.toLowerCase(locale)) || listR.contains(Resources.getSystem().getConfiguration().getLocales().get(0).getLanguage().toLowerCase(locale))) {
            int i2 = yqb.setting_message_audio_transcription;
            String strI0 = i0(cic.z1);
            Boolean boolValueOf = Boolean.valueOf(kpVar.g.getBoolean("audio.transcription.enabled", true));
            str = null;
            e4d e4dVar2 = new e4d(i2, strI0, null, null, boolValueOf, 2);
            e4dVar2.Z = true;
            arrayList.add(e4dVar2);
        } else {
            str = null;
        }
        arrayList.add(e4d.a(yqb.setting_message_stickers, i0(cic.Y2), str));
        return arrayList;
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final String t1() {
        return i0(cic.y1);
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final void u1(int i) {
    }

    @Override // ru.ok.messages.settings.FrgBaseSettings
    public final void v1(int i, Object obj) {
        kp kpVar = vl.o.a().c;
        if (i == yqb.setting_message_send_by_enter) {
            kpVar.i("app.messages.send.by.enter", ((Boolean) obj).booleanValue());
            return;
        }
        if (i == yqb.setting_message_in_app_browser) {
            Boolean bool = (Boolean) obj;
            ((o2a) ((k93) this.t1.b)).b().g("ACTION_IN_APP_BROWSER", bool.booleanValue() ? "1" : "2");
            kpVar.i("app.messages.inAppBrowser", bool.booleanValue());
            return;
        }
        if (i == yqb.setting_message_replace_emoji) {
            Boolean bool2 = (Boolean) obj;
            ((o2a) ((k93) this.t1.b)).b().g("REPLACE_EMOJI", bool2.booleanValue() ? "1" : "0");
            kpVar.i("app.messages.replace.emoji", bool2.booleanValue());
        } else if (i == yqb.setting_message_reactions_double_tap) {
            Boolean bool3 = (Boolean) obj;
            ((o2a) ((k93) this.t1.b)).b().g("ENABLE_DOUBLE_TAP_REACTIONS", bool3.booleanValue() ? "1" : "0");
            kpVar.i("app.messages.enable.double.tap.reactions", bool3.booleanValue());
        } else if (i == yqb.setting_message_audio_transcription) {
            Boolean bool4 = (Boolean) obj;
            ((o2a) ((k93) this.t1.b)).b().g("ENABLE_AUDIO_TRANSCRIPTION", bool4.booleanValue() ? "1" : "0");
            kpVar.i("audio.transcription.enabled", bool4.booleanValue());
            xs7.E(xs7.A(this), ((n3a) ((pae) ((o2a) ((k93) this.t1.b)).getAccessor().c(pae.class))).b().plus(sk9.a), null, new g16(this, null), 2);
        }
    }
}
