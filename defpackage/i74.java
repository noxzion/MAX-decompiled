package defpackage;

import android.database.Cursor;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoTimeoutException;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Callable;
import one.me.common.drawable.SavedMessagesIconDrawable;
import one.me.notifications.settings.screens.dialog.DialogNotificationsSettingsScreen;
import org.apache.http.util.LangUtils;
import org.webrtc.EglThread;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class i74 implements j26, e26, kt0, i83, otc, of3, ko4, lo4, EglThread.ReleaseMonitor, lh7, kh7 {
    public final /* synthetic */ int a;

    public /* synthetic */ i74(int i) {
        this.a = i;
    }

    private final void b() {
    }

    private final void c() {
    }

    public Constructor a() {
        switch (this.a) {
            case 1:
                if (Boolean.TRUE.equals(Class.forName("androidx.media3.decoder.flac.FlacLibrary").getMethod("isAvailable", null).invoke(null, null))) {
                    return Class.forName("androidx.media3.decoder.flac.FlacExtractor").asSubclass(e75.class).getConstructor(Integer.TYPE);
                }
                return null;
            default:
                return Class.forName("androidx.media3.decoder.midi.MidiExtractor").asSubclass(e75.class).getConstructor(null);
        }
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 7:
                ((m00) obj).m = "";
                break;
            case 11:
                udd.s("mu4", "Can't invalidate", (Throwable) obj);
                break;
            default:
                udd.s("l95", "failed favorites obs", (Throwable) obj);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        switch (this.a) {
            case 0:
                return ((OneMeRoomDatabase) obj).y();
            case 3:
                woe woeVar = (woe) obj;
                woeVar.getClass();
                Bundle bundle = new Bundle();
                e8c e8cVar = woeVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(e8cVar.o);
                po5 po5VarListIterator = e8cVar.listIterator(0);
                while (po5VarListIterator.hasNext()) {
                    arrayList.add(((uoe) po5VarListIterator.next()).f());
                }
                bundle.putParcelableArrayList(woe.e, arrayList);
                return bundle;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new f44((y7e) obj);
            case LangUtils.HASH_SEED /* 17 */:
                return new g44((z7e) obj);
            case 22:
                ha5 ha5Var = (ha5) obj;
                ha5Var.getClass();
                return new y63(2, new g74(3, ha5Var));
            case 23:
                final ha5 ha5Var2 = (ha5) obj;
                Objects.requireNonNull(ha5Var2);
                final int i = 0;
                return new mv9(2, new Callable() { // from class: w85
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i2 = i;
                        ha5 ha5Var3 = ha5Var2;
                        switch (i2) {
                            case 0:
                                ha5Var3.getClass();
                                pec pecVarA = pec.a(0, "SELECT COUNT(*) FROM favorite_stickers");
                                aec aecVar = ha5Var3.a;
                                aecVar.b();
                                Cursor cursorO = aecVar.o(pecVarA, null);
                                try {
                                    long j = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
                                    cursorO.close();
                                    pecVarA.m();
                                    return Long.valueOf(j);
                                } catch (Throwable th) {
                                    cursorO.close();
                                    pecVarA.m();
                                    throw th;
                                }
                            default:
                                return ha5Var3.c();
                        }
                    }
                });
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return ((OneMeRoomDatabase) obj).B();
            case 25:
                final ha5 ha5Var3 = (ha5) obj;
                Objects.requireNonNull(ha5Var3);
                final int i2 = 1;
                return new mv9(2, new Callable() { // from class: w85
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i22 = i2;
                        ha5 ha5Var32 = ha5Var3;
                        switch (i22) {
                            case 0:
                                ha5Var32.getClass();
                                pec pecVarA = pec.a(0, "SELECT COUNT(*) FROM favorite_stickers");
                                aec aecVar = ha5Var32.a;
                                aecVar.b();
                                Cursor cursorO = aecVar.o(pecVarA, null);
                                try {
                                    long j = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
                                    cursorO.close();
                                    pecVarA.m();
                                    return Long.valueOf(j);
                                } catch (Throwable th) {
                                    cursorO.close();
                                    pecVarA.m();
                                    throw th;
                                }
                            default:
                                return ha5Var32.c();
                        }
                    }
                });
            case 26:
                ha5 ha5Var4 = (ha5) obj;
                ha5Var4.getClass();
                uh uhVar = new uh(ha5Var4, 7, pec.a(0, "SELECT id FROM favorite_stickers ORDER BY `index` ASC"));
                return js.g((OneMeRoomDatabase) ha5Var4.a, new String[]{"favorite_stickers"}, uhVar);
            case 27:
                return new phd(((p95) obj).a(), new g95(11), 0);
            default:
                return new lx7(((p95) obj).a(), new g95(12), 3);
        }
    }

    @Override // defpackage.kt0
    public lt0 e(Bundle bundle) {
        boolean z = false;
        int i = bundle.getInt(Integer.toString(0, 36), -1);
        int[] intArray = bundle.getIntArray(Integer.toString(1, 36));
        int i2 = bundle.getInt(Integer.toString(2, 36), -1);
        if (i >= 0 && i2 >= 0) {
            z = true;
        }
        swb.e(z);
        intArray.getClass();
        return new pb4(i, i2, intArray);
    }

    @Override // defpackage.i83
    public Object h(uwb uwbVar) {
        switch (this.a) {
            case 5:
                Set setB = uwbVar.b(pjb.a(u90.class));
                ea6 ea6Var = ea6.c;
                if (ea6Var == null) {
                    synchronized (ea6.class) {
                        try {
                            ea6Var = ea6.c;
                            if (ea6Var == null) {
                                ea6Var = new ea6(0);
                                ea6.c = ea6Var;
                            }
                        } finally {
                        }
                    }
                }
                return new dc4(setB, ea6Var);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return ExecutorsRegistrar.lambda$getComponents$4(uwbVar);
            case 13:
                return ExecutorsRegistrar.lambda$getComponents$5(uwbVar);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return ExecutorsRegistrar.lambda$getComponents$6(uwbVar);
            default:
                return ExecutorsRegistrar.lambda$getComponents$7(uwbVar);
        }
    }

    @Override // defpackage.otc
    public int i(int i) {
        k77[] k77VarArr = DialogNotificationsSettingsScreen.Y;
        return 4;
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        switch (this.a) {
            case 18:
                ((hya) obj).x0(new ExoPlaybackException(2, new ExoTimeoutException("Player release timed out."), 1003));
                break;
            case 19:
                ((gya) obj).p();
                break;
            case 20:
                ((gya) obj).getClass();
                break;
            default:
                ((hya) obj).i0();
                break;
        }
    }

    @Override // org.webrtc.EglThread.ReleaseMonitor
    public boolean onRelease(EglThread eglThread) {
        return EglThread.lambda$create$1(eglThread);
    }

    @Override // defpackage.ko4, defpackage.lo4
    public void release() {
        int i = this.a;
    }
}
