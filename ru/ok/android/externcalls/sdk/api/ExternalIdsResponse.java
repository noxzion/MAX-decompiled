package ru.ok.android.externcalls.sdk.api;

import defpackage.ge1;
import defpackage.h67;
import defpackage.m67;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import ru.ok.android.api.json.JsonParseException;
import ru.ok.android.api.json.JsonTypeMismatchException;
import ru.ok.android.externcalls.sdk.id.ParticipantId;
import ru.ok.android.externcalls.sdk.log.GlobalRTCLogger;

/* loaded from: classes2.dex */
public class ExternalIdsResponse {
    public static final h67 INSTANCE = new h67() { // from class: ru.ok.android.externcalls.sdk.api.ExternalIdsResponse.1
        private void parseIds(Map<ge1, ParticipantId> map, m67 m67Var, boolean z) throws JsonTypeMismatchException, IOException {
            m67Var.s();
            while (m67Var.hasNext()) {
                String strT = m67Var.T();
                try {
                    map.put(ge1.a(strT), ParticipantId.withoutDeviceId(m67Var.H(), z));
                } catch (NumberFormatException unused) {
                    GlobalRTCLogger.log(ExternalIdsResponse.LOG_TAG, "got not parsable internal id '" + strT + "'");
                }
            }
            m67Var.q();
        }

        @Override // defpackage.h67
        public ExternalIdsResponse parse(m67 m67Var) throws JsonParseException, IOException {
            HashMap map = new HashMap();
            m67Var.s();
            while (m67Var.hasNext()) {
                String strT = m67Var.T();
                strT.getClass();
                if (strT.equals("external_ids")) {
                    parseIds(map, m67Var, false);
                } else if (strT.equals("anonym_ids")) {
                    parseIds(map, m67Var, true);
                } else {
                    m67Var.z();
                }
            }
            m67Var.q();
            return new ExternalIdsResponse(map);
        }
    };
    private static final String LOG_TAG = "ExternalIdsResponse";
    private final Map<ge1, ParticipantId> internalToExternal;

    public ExternalIdsResponse(Map<ge1, ParticipantId> map) {
        this.internalToExternal = map;
    }

    public Map<ge1, ParticipantId> getMapping() {
        return this.internalToExternal;
    }
}
