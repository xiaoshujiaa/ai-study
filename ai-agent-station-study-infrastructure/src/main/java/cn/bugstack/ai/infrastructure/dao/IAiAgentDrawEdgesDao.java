package cn.bugstack.ai.infrastructure.dao;

import cn.bugstack.ai.infrastructure.dao.po.AiAgentDrawEdges;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * AI智能体拖拉拽配置连线表 DAO
 * @author bugstack虫洞栈
 * @description AI智能体拖拉拽配置连线表数据访问对象
 */
@Mapper
public interface IAiAgentDrawEdgesDao {

    /**
     * 插入连线配置
     * @param aiAgentDrawEdges 连线配置对象
     * @return 影响行数
     */
    int insert(AiAgentDrawEdges aiAgentDrawEdges);

    /**
     * 批量插入连线配置
     * @param edgesList 连线配置列表
     * @return 影响行数
     */
    int batchInsert(List<AiAgentDrawEdges> edgesList);

    /**
     * 根据ID更新连线配置
     * @param aiAgentDrawEdges 连线配置对象
     * @return 影响行数
     */
    int updateById(AiAgentDrawEdges aiAgentDrawEdges);

    /**
     * 根据配置ID和连线ID更新连线配置
     * @param aiAgentDrawEdges 连线配置对象
     * @return 影响行数
     */
    int updateByConfigIdAndEdgeId(AiAgentDrawEdges aiAgentDrawEdges);

    /**
     * 根据ID删除连线配置
     * @param id 主键ID
     * @return 影响行数
     */
    int deleteById(Long id);

    /**
     * 根据配置ID删除所有连线配置
     * @param configId 配置ID
     * @return 影响行数
     */
    int deleteByConfigId(String configId);

    /**
     * 根据配置ID和连线ID删除连线配置
     * @param configId 配置ID
     * @param edgeId 连线ID
     * @return 影响行数
     */
    int deleteByConfigIdAndEdgeId(String configId, String edgeId);

    /**
     * 根据ID查询连线配置
     * @param id 主键ID
     * @return 连线配置对象
     */
    AiAgentDrawEdges queryById(Long id);

    /**
     * 根据配置ID和连线ID查询连线配置
     * @param configId 配置ID
     * @param edgeId 连线ID
     * @return 连线配置对象
     */
    AiAgentDrawEdges queryByConfigIdAndEdgeId(String configId, String edgeId);

    /**
     * 根据配置ID查询所有连线配置
     * @param configId 配置ID
     * @return 连线配置列表
     */
    List<AiAgentDrawEdges> queryByConfigId(String configId);

    /**
     * 根据源节点ID查询连线配置
     * @param sourceNodeId 源节点ID
     * @return 连线配置列表
     */
    List<AiAgentDrawEdges> queryBySourceNodeId(String sourceNodeId);

    /**
     * 根据目标节点ID查询连线配置
     * @param targetNodeId 目标节点ID
     * @return 连线配置列表
     */
    List<AiAgentDrawEdges> queryByTargetNodeId(String targetNodeId);

    /**
     * 根据连线类型查询连线配置
     * @param edgeType 连线类型
     * @return 连线配置列表
     */
    List<AiAgentDrawEdges> queryByEdgeType(String edgeType);

}