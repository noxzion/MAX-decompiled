package defpackage;

import android.database.Cursor;
import com.google.android.gms.tasks.Task;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.HttpStatus;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final /* synthetic */ class g95 implements of3, j26, cr3, v1b {
    public final /* synthetic */ int a;

    public /* synthetic */ g95(int i) {
        this.a = i;
    }

    @Override // defpackage.of3
    public void accept(Object obj) {
        switch (this.a) {
            case 0:
                udd.p("l95", "on next favorite ids to subject: %s", (List) obj);
                break;
            case 1:
                udd.s("l95", "load: failed", (Throwable) obj);
                break;
            case 2:
                udd.s("l95", "onAssetsUpdate: failed to store fav sticker sets", (Throwable) obj);
                break;
            case 3:
                udd.s("l95", "setFavoriteStickerSetMoved: failed", (Throwable) obj);
                break;
            case 6:
                udd.s("l95", "clear: failed to clear fav stickers repository", (Throwable) obj);
                break;
            case 20:
                udd.s("fa5", "failed favorites obs", (Throwable) obj);
                break;
            case 21:
                udd.p("fa5", "on next favorite sticker ids to subject: %s", (List) obj);
                break;
            case 22:
                udd.s("fa5", "load stickers: failed", (Throwable) obj);
                break;
            default:
                udd.s("fa5", "clear: failed to clear repository", (Throwable) obj);
                break;
        }
    }

    @Override // defpackage.j26
    /* renamed from: apply */
    public Object mo45apply(Object obj) {
        final int i = 0;
        int i2 = 2;
        c73 c73Var = c73.a;
        switch (this.a) {
            case 4:
                return new phd(((p95) obj).a(), new g95(10), 0);
            case 5:
                return new w63(((p95) obj).a(), i2, new g95(8));
            case 6:
            case 20:
            case 21:
            case 22:
            case 23:
            default:
                return ((xm8) obj).a.D0.x(j10.y0);
            case 7:
                return ((q95) obj).a;
            case 8:
                y95 y95Var = (y95) obj;
                y95Var.getClass();
                return new y63(2, new g74(2, y95Var));
            case 9:
                return ((OneMeRoomDatabase) obj).A();
            case 10:
                final y95 y95Var2 = (y95) obj;
                Objects.requireNonNull(y95Var2);
                return new mv9(2, new Callable() { // from class: n95
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i3 = i;
                        y95 y95Var3 = y95Var2;
                        switch (i3) {
                            case 0:
                                y95Var3.getClass();
                                pec pecVarA = pec.a(0, "SELECT COUNT(*) FROM favorite_sticker_sets");
                                aec aecVar = y95Var3.a;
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
                                return y95Var3.c();
                        }
                    }
                });
            case 11:
                final y95 y95Var3 = (y95) obj;
                Objects.requireNonNull(y95Var3);
                final int i3 = 1;
                return new mv9(2, new Callable() { // from class: n95
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int i32 = i3;
                        y95 y95Var32 = y95Var3;
                        switch (i32) {
                            case 0:
                                y95Var32.getClass();
                                pec pecVarA = pec.a(0, "SELECT COUNT(*) FROM favorite_sticker_sets");
                                aec aecVar = y95Var32.a;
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
                                return y95Var32.c();
                        }
                    }
                });
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                y95 y95Var4 = (y95) obj;
                y95Var4.getClass();
                uh uhVar = new uh(y95Var4, 6, pec.a(0, "SELECT id FROM favorite_sticker_sets ORDER BY `index` ASC"));
                return js.g((OneMeRoomDatabase) y95Var4.a, new String[]{"favorite_sticker_sets"}, uhVar);
            case 13:
                kt ktVar = (kt) obj;
                return new q95(ktVar.Y, ktVar.o);
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return c73Var;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return c73Var;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return c73Var;
            case LangUtils.HASH_SEED /* 17 */:
                kt ktVar2 = (kt) obj;
                return new z95(ktVar2.Y, ktVar2.c);
            case 18:
                return c73Var;
            case 19:
                return c73Var;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new ArrayList((List) obj);
            case 25:
                return ((z95) obj).a;
        }
    }

    @Override // defpackage.cr3
    public Object l(Task task) {
        switch (this.a) {
            case 26:
                return Integer.valueOf(HttpStatus.SC_FORBIDDEN);
            default:
                return -1;
        }
    }

    @Override // defpackage.v1b
    public boolean test(Object obj) {
        return ((sna) obj).a == 167;
    }
}
