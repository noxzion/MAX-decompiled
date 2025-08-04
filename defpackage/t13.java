package defpackage;

import java.util.Collection;
import java.util.Map;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.devmenu.DevMenuScreen;
import one.me.login.inputname.InputNameScreen;
import one.me.notifications.settings.screens.dialog.DialogNotificationsSettingsScreen;
import one.me.sdk.concurrent.watchdog.ThreadExecutorStuckException;
import one.me.sdk.uikit.common.button.OneMeButton;
import org.apache.http.util.LangUtils;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class t13 implements u16 {
    public final /* synthetic */ int a;

    public /* synthetic */ t13(int i) {
        this.a = i;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        v0a v0aVar = v0a.c;
        s0a s0aVar = s0a.o;
        u0a u0aVar = u0a.a;
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                k77[] k77VarArr = v13.k;
                break;
            case 1:
                udd.s("OneMeExecutors", "hanged threads", new ThreadExecutorStuckException((Collection) obj));
                break;
            case 2:
                udd.s("OneMeExecutors", "stucked threads", new ThreadExecutorStuckException((Collection) obj));
                break;
            case 4:
                wia wiaVar = (wia) obj;
                break;
            case 5:
                ((pda) obj).getIcon();
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                un3 un3Var = (un3) obj;
                break;
            case 10:
                ((Boolean) obj).getClass();
                break;
            case 11:
                fu3 fu3Var = (fu3) obj;
                if (fu3Var instanceof ju3) {
                    break;
                }
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                int i = DevMenuScreen.x0;
                hf4.c.P1().d();
                break;
            case 13:
                k77[] k77VarArr2 = DialogNotificationsSettingsScreen.Y;
                lp9.c.P1().d();
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                break;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                Map map = ((fp8) obj).f;
                Object obj2 = map != null ? map.get("url") : null;
                if (obj2 instanceof String) {
                    break;
                }
                break;
            case LangUtils.HASH_SEED /* 17 */:
                mt0.O(wn6.h(f25.z0.getAndIncrement(), "service-watchdog-"), new b25((Runnable) obj, 0));
                break;
            case 18:
                break;
            case 19:
                Long l = (Long) obj;
                l.longValue();
                break;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                nrc nrcVar = (nrc) obj;
                break;
            case 26:
                OneMeButton oneMeButton = (OneMeButton) obj;
                k77[] k77VarArr3 = InputNameScreen.F0;
                oneMeButton.setText(utb.oneme_login_input_name_continue_button_disabled);
                oneMeButton.setMode(u0aVar);
                oneMeButton.setAppearance(s0aVar);
                oneMeButton.setSize(v0aVar);
                oneMeButton.setEnabled(false);
                break;
            case 27:
                OneMeButton oneMeButton2 = (OneMeButton) obj;
                k77[] k77VarArr4 = InputNameScreen.F0;
                oneMeButton2.setId(jpb.oneme_login_input_name_continue_btn);
                oneMeButton2.setText(utb.oneme_login_input_name_continue_button_active);
                oneMeButton2.setMode(u0aVar);
                oneMeButton2.setAppearance(s0aVar);
                oneMeButton2.setSize(v0aVar);
                oneMeButton2.setEnabled(true);
                break;
        }
        return r1g.l(((TamErrorException) obj).a);
    }
}
