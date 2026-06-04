package models

import org.json.JSONObject

data class SyncLog(
    val id: String,
    val ownerId: String,
    var deviceId: String,
    var lastSyncedAt: String? = null,
    var syncStatus: String,
    var createdAt: String
) {
    fun toMap() = mapOf(
        "id" to id,
        "owner_id" to ownerId,
        "device_id" to deviceId,
        "last_synced_at" to lastSyncedAt,
        "sync_status" to syncStatus,
        "created_at" to createdAt
    )

    fun toJson() = JSONObject(toMap()).toString()

    companion object {
        fun fromMap(map: Map<String, Any?>) = SyncLog(
            id = map["id"]?.toString().orEmpty(),
            ownerId = map["owner_id"]?.toString().orEmpty(),
            deviceId = map["device_id"]?.toString().orEmpty(),
            lastSyncedAt = map["last_synced_at"]?.toString(),
            syncStatus = map["sync_status"]?.toString().orEmpty(),
            createdAt = map["created_at"]?.toString().orEmpty()
        )

        fun fromJson(source: String) =
            fromMap(JSONObject(source).toMap() as Map<String, Any?>)
    }
}
