package cn.bugstack.ai.infrastructure.dao;

import cn.bugstack.ai.infrastructure.dao.po.AiAgentDrawRelations;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * AI智能体拖拉拽配置关系表 DAO
 * @author bugstack虫洞栈
 * @description AI智能体拖拉拽配置关系表数据访问对象
 */
@Mapper
public interface IAiAgentDrawRelationsDao {

    /**
     * 插入关系配置
     * @param aiAgentDrawRelations 关系配置对象
     * @return 影响行数
     */
    int insert(AiAgentDrawRelations aiAgentDrawRelations);

    /**
     * 批量插入关系配置
     * @param relationsList 关系配置列表
     * @return 影响行数
     */
    int batchInsert(List<AiAgentDrawRelations> relationsList);

    /**
     * 根据ID更新关系配置
     * @param aiAgentDrawRelations 关系配置对象
     * @return 影响行数
     */
    int updateById(AiAgentDrawRelations aiAgentDrawRelations);

    /**
     * 根据配置ID、源节点ID和目标节点ID更新关系配置
     * @param aiAgentDrawRelations 关系配置对象
     * @return 影响行数
     */
    int updateByConfigIdAndNodes(AiAgentDrawRelations aiAgentDrawRelations);

    /**
     * 更新同步状态
     * @param id 主键ID
     * @param syncStatus 同步状态
     * @return 影响行数
     */
    int updateSyncStatus(Long id, Integer syncStatus);

    /**
     * 根据ID删除关系配置
     * @param id 主键ID
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 根据配置ID删除所有关系配置
     * @param configId 配置ID
     * @return 影响行数
     */
    int deleteByConfigId(String configId);

    /**
     * 根据ID查询关系配置
     * @param id 主键ID
     * @return 关系配置对象
     */
    AiAgentDrawRelations queryById(Long id);

    /**
     * 根据配置ID查询所有关系配置
     * @param configId 配置ID
     * @return 关系配置列表
     */
    List<AiAgentDrawRelations> queryByConfigId(String configId);

    /**
     * 根据源类型和源引用ID查询关系配置
     * @param sourceType 源类型
     * @param sourceRefId 源引用ID
     * @return 关系配置列表
     */
    List<AiAgentDrawRelations> queryBySourceRef(String sourceType, String sourceRefId);

    /**
     * 根据目标类型和目标引用ID查询关系配置
     * @param targetType 目标类型
     * @param targetRefId 目标引用ID
     * @return 关系配置列表
     */
    List<AiAgentDrawRelations> queryByTargetRef(String targetType, String targetRefId);

    /**
     * 根据同步状态查询关系配置
     * @param syncStatus 同步状态
     * @return 关系配置列表
     */
    List<AiAgentDrawRelations> queryBySyncStatus(Integer syncStatus);

    /**
     * 根据关系类型查询关系配置
     * @param relationType 关系类型
     * @return 关系配置列表
     */
    List<AiAgentDrawRelations> queryByRelationType(String relationType);

}